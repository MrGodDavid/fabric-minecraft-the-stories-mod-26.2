package net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.image;

import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * @author Mr. GodDavid
 * @since 10/14/2026
 */
public final class AtlasCropper {

    static void crop(ImageCropperContext context) {
        int width = context.getWidth();
        int height = context.getHeight();
        try {
            File targetedFile = new File(context.getDirectory().toString().concat(context.getFileName()).concat("_atlas.png"));
            BufferedImage atlasImage = ImageIO.read(targetedFile);
            int atlasWidth = atlasImage.getWidth();
            int atlasHeight = atlasImage.getHeight();
            if (atlasWidth > width) {
                throw new RuntimeException("Atlas image: " + targetedFile.getAbsolutePath() + " is too big! The width, "
                        + atlasWidth + "exceeds the limit width: " + width + "px!");
            }
            if (atlasHeight < height) {
                throw new RuntimeException("Atlas image: " + targetedFile.getAbsolutePath() + " is too small! The height, " +
                        +atlasHeight + "does not exceed the minimum height: " + height + "px!");
            }

            int numOfImage = atlasHeight / height;
            final int x = 0;
            int y = 0;
            for (int i = 0; i < numOfImage; i++) {
                BufferedImage croppedImage = atlasImage.getSubimage(x, y, width, height);
                BufferedImage paintedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = paintedImage.createGraphics();
                g2d.drawImage(croppedImage, 0, 0, null);
                g2d.dispose();
                File paintedFile = new File(context.getOutputDirectory().toString()
                        .concat(context.getFileName()).concat("_")
                        .concat(String.valueOf(i).concat(".png")));
                ImageIO.write(paintedImage, "png", paintedFile);
                y += height;
            }

        } catch (Exception e) {
            MtsLogger.error(e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    private AtlasCropper() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
