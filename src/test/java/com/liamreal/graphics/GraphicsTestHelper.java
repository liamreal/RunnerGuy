package com.liamreal.graphics;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
public class GraphicsTestHelper {



    // compare pixel RGB values for 2 BufferedImage objects
    public static boolean comparePixels(BufferedImage img1, BufferedImage img2)
    {
        // check width/height
        if (img1.getWidth() != img2.getWidth()) { return false; }
        if (img1.getHeight() != img2.getHeight()) { return false; }
        // compare each (x, y)
        for (int x = 0; x < img1.getWidth(); x++) 
        {
            for (int y = 0; y < img1.getHeight(); y++) 
            {
                // if ANY different, not same image
                if (img1.getRGB(x, y) != img2.getRGB(x, y)) { return false; }
            }
        }
        // otherwise must be same
        return true;
    }


    public static void main(String args[]) {

        File fileObj = new File("src/test/resources/image/2x2.png");
        BufferedImage img;
        try {
            img = ImageIO.read(fileObj);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException();
        }

        for (int x = 0; x < img.getWidth(); x++) 
        {
            for (int y = 0; y < img.getHeight(); y++) 
            {
                int color = img.getRGB(x, y);
                // Components will be in the range of 0..255:
                int red = (color & 0xff0000) >> 16;
                int green = (color & 0xff00) >> 8;
                int blue = color & 0xff;
                System.out.println(String.format("%d: (%d, %d, %d)", img.getRGB(x, y), red, green, blue));
            }
        }


        return;
    }
}
