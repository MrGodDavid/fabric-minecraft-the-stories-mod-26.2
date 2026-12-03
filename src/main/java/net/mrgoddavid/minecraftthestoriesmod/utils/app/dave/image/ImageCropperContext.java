package net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.image;

import net.mrgoddavid.minecraftthestoriesmod.utils.directory.Directory;

/**
 * @author Mr. GodDavid
 * @since 10/14/2026
 */
public final class ImageCropperContext {

    private final Directory directory;
    private final Directory outputDirectory;
    private final String fileName;
    private final int width;
    private final int height;

    public ImageCropperContext(Builder builder) {
        this.directory = builder.directory;
        this.outputDirectory = builder.outputDirectory;
        this.fileName = builder.fileName;
        this.width = builder.width;
        this.height = builder.height;
    }

    public Directory getDirectory() {
        return directory;
    }

    public Directory getOutputDirectory() {
        return outputDirectory;
    }

    public String getFileName() {
        return fileName;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * @author Mr. GodDavid
     * @since 10/14/2026
     */
    public static final class Builder {

        private Directory directory;
        private Directory outputDirectory;
        private String fileName;
        private int width;
        private int height;

        public Builder() {
            this.directory = null;
            this.outputDirectory = null;
            this.fileName = "NULL";
            this.width = 8;
            this.height = 8;
        }

        public ImageCropperContext build() {
            return new ImageCropperContext(this);
        }

        public Builder inputDirectory(Directory directory) {
            this.directory = directory;
            return this;
        }

        public Builder outputDirectory(Directory outputDirectory) {
            this.outputDirectory = outputDirectory;
            return this;
        }

        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        public Builder width(int width) {
            this.width = width;
            return this;
        }

        public Builder height(int height) {
            this.height = height;
            return this;
        }
    }
}
