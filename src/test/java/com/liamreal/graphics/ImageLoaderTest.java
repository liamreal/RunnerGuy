package com.liamreal.graphics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public class ImageLoaderTest {
    @Test
    public void testLoadMissingTextureReturnsNull() {
        BufferedImage result = ImageLoader.load("");
        assertNull(result);
    }
    @Test
    public void testLoadMissingFileReturnsNull() {
        BufferedImage result = ImageLoader.load("does_not_exist.png");
        assertNull(result);
    }
    @Test
    public void testLoadInvalidImageReturnsNull() throws Exception {
        Path invalidFile = Files.createTempFile("invalid", ".png");
        Files.writeString(invalidFile, "not an image");
        BufferedImage result = ImageLoader.load(invalidFile);
        assertNull(result);
    }
    @Test
    public void testLoadExistingTexture() {
        assertNotNull(ImageLoader.load("src/test/resources/test.png"));
    }

    @Test
    public void test_loadSameTextures_whenDifferentFiles_returnsTrue() {
        BufferedImage player = ImageLoader.load("src/test/resources/image/player/player.png");
        BufferedImage playerSame = ImageLoader.load("src/test/resources/image/player/same_player.png");
        assertTrue(GraphicsTestHelper.comparePixels(player, playerSame));
    }
    @Test
    public void test_loadDifferentTextures_returnsFalse() {
        BufferedImage player = ImageLoader.load("src/test/resources/image/player/player.png");
        BufferedImage playerOther = ImageLoader.load("src/test/resources/image/player/other_player.png");
        assertFalse(GraphicsTestHelper.comparePixels(player, playerOther));
    }

}