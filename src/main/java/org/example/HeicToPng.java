package org.example;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;

public class HeicToPng {

    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.out.println("Usage:");
            System.out.println("  ./gradlew run --args=\"input.heic output.png\"");
            return;
        }

        System.out.println("Java version: " + System.getProperty("java.version"));

        // Discover ImageIO plugins
        ImageIO.scanForPlugins();

        System.out.println("Available readers:");
        System.out.println(Arrays.toString(ImageIO.getReaderFormatNames()));

        File input = new File(args[0]);
        File output = new File(args[1]);

        BufferedImage image = ImageIO.read(input);

        if (image == null) {
            throw new IllegalStateException(
                    "HEIC decoding failed (ImageIO.read returned null)."
            );
        }

        ImageIO.write(image, "png", output);

        System.out.println("SUCCESS");
        System.out.println("Wrote: " + output.getAbsolutePath());
        System.out.println("Size: " + image.getWidth() + "x" + image.getHeight());
    }
}