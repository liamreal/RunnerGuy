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
}
