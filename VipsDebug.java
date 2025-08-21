import app.photofox.vipsffm.VImage;
import app.photofox.vipsffm.Vips;

public class VipsDebug {
  public static void main(String[] args) {
    if (args.length != 1) {
      System.err.println("usage: java -jar vips-dbg.jar <filename>");
    }
    Vips.init();
    Vips.run(arena -> {
      VImage.newFromFile(arena, args[0]).writeToFile("out-ffm.png");
    });
  }
}
