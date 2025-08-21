#include <vips/vips.h>

int main(int argc, char **argv) {
    VipsImage *in;

    if (argc != 2) {
        g_printerr("usage: %s <filename>\n", argv[0]);
        return 1;
    }

    if (VIPS_INIT(argv[0])) {
        vips_error_exit(NULL);
    }

    if (!(in = vips_image_new_from_file(argv[1], NULL))) {
        vips_error_exit(NULL);
    }

    if (vips_pngsave(in, "out-c.png", NULL)) {
        vips_error_exit(NULL);
    }

    g_object_unref(in);
    vips_shutdown();

    return 0;
}

