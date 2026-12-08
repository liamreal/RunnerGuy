package com.liamreal.graphics;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.image.BufferedImage;

public class SpriteSheetTest {
    private BufferedImage testImage;
    private String testPath;

    @BeforeEach
    void setUp() {
        testPath = "src/test/resources/test.png";
        testImage = ImageLoader.load(testPath);
    }

    @Test
    public void test_SpriteSheet_returnsValidSpritesheet_correctHeightAndWidth() {
        SpriteSheet spriteSheet = new SpriteSheet(testImage, 64, 32);
        assertEquals(64, spriteSheet.getSpriteWidth());
        assertEquals(32, spriteSheet.getSpriteHeight());
    }
    @Test
    public void test_SpriteSheet_returnsValidSpritesheet_correctImage() {
        SpriteSheet spriteSheet = new SpriteSheet(testImage, 64, 32);
        assertNotNull(spriteSheet.getImage());
        assertTrue(GraphicsTestHelper.comparePixels(testImage, spriteSheet.getImage()));
    }
    @Test
    public void test_SpriteSheet_throwsException_whenNullImage() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new SpriteSheet(null, 64, 32)
        );
        assertEquals("SpriteSheet image cannot be null", exception.getMessage());
    }
    @Test
    public void test_SpriteSheet_throwsException_whenInvalidWidth() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new SpriteSheet(testImage, 0, 32)
        );
        assertEquals("SpriteSheet must have positive spriteWidth and spriteHeight", exception.getMessage());
    }
    @Test
    public void test_SpriteSheet_throwsException_whenInvalidHeight() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new SpriteSheet(testImage, 32, 0)
        );
        assertEquals("SpriteSheet must have positive spriteWidth and spriteHeight", exception.getMessage());
    }
    @Test
    public void test_updateImage_appliesNewImage() {
        SpriteSheet spriteSheet = new SpriteSheet(testImage, 64, 32);
        // ensure original image correct
        assertSame(
            testImage,
            spriteSheet.getImage()
        );
        BufferedImage newImage =
            new BufferedImage(
                128,
                64,
                BufferedImage.TYPE_INT_ARGB
            );
        spriteSheet.updateImage(newImage);
        // ensure new image applied
        assertSame(
            newImage,
            spriteSheet.getImage()
        );
        // new image applied in spritesheet should have same pixels (since it is the same image)
        assertTrue(GraphicsTestHelper.comparePixels(newImage, spriteSheet.getImage()));
    }
}