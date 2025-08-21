# vips-ffm JPEG2000 reading bug reproduction

This repository contains a very simple vips program to read in an image file and write it to a PNG.
Two implementations are provided, a C-based one (`vips-dbg.c`) and a Java-based one using vips-ffm (`VipsDebug.java`).

To reproduce the issue with reading JPEG2000 images with vips-ffm, first build the programs:

```
$ clang vips-dbg.c -o vips-dbg $(pkg-config vips --cflags --libs)
$ gradle shadowJar
```

The input image is `fox.jpg` from the vips-ffm repository converted to JPEG2000 using vips/openjp2:

```
$ vipsheader fox.jp2
fox.jp2: 3115x3853 uchar, 3 bands, srgb, jp2kload
```

Then run the C sample to demonstrate that reading a JPEG2000 with libvips by itself works fine:

```
$ ./vips-dbg fox.jp2
$ vipsheader out-c.png
out-c.png: 3115x3853 uchar, 3 bands, srgb, pngload
```

Next, run the Java app to reproduce the vips-ffm problem:

```
$ java --enable-native-access=ALL-UNNAMED -jar ./build/libs/vips-dbg-all.jar fox.jp2
Exception in thread "main" app.photofox.vipsffm.VipsError: invalid output pointer from command vips_foreign_find_load argument result: VipsForeignLoad: "fox.jp2" is not a known file format

        at app.photofox.vipsffm.VipsValidation.throwInvalidOutputError(VipsValidation.java:41)
        at app.photofox.vipsffm.VipsHelper.foreign_find_load(VipsHelper.java:2044)
        at app.photofox.vipsffm.VImage.newFromFile(VImage.java:9844)
        at VipsDebug.lambda$main$0(VipsDebug.java:11)
        at app.photofox.vipsffm.Vips.run(Vips.java:25)
        at VipsDebug.main(VipsDebug.java:10)
```
