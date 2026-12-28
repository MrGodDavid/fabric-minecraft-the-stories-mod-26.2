package net.mrgoddavid.minecraftthestoriesmod.gui.components;

import com.google.common.collect.Lists;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Mr. GodDavid
 * @since 12/27/2026
 */
public class GridContainerWidget extends AbstractWidget {

    private final String id;
    private final Identifier texture;
    private final int columns;
    private final int rows;
    private final int tileSize;
    private final int textureU;
    private final int textureV;
    private final int textureWidth;
    private final int textureHeight;

    public GridContainerWidget(
            String id,
            int x,
            int y,
            int columns,
            int rows,
            int tileSize,
            Identifier texture,
            int textureU,
            int textureV,
            int textureWidth,
            int textureHeight
    ) {
        super(x, y, columns * tileSize, rows * tileSize, Component.empty());
        if (columns <= 0 || rows <= 0 || tileSize <= 0) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "Grid dimensions and tile size must be positive.");
        }
        if (textureWidth <= 0 || textureHeight <= 0) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "Grid texture width and height must be positive.");
        }
        this.id = id;
        this.texture = texture;
        this.textureU = textureU;
        this.textureV = textureV;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.columns = columns;
        this.rows = rows;
        this.tileSize = tileSize;
        this.active = false;
    }

    public int getTileSize() {
        return this.tileSize;
    }

    public boolean contains(int col, int row) {
        return col >= 0 && col < this.columns && row >= 0 && row < this.rows;
    }

    public int getPixelX(int column) {
        return this.getX() + column * this.tileSize;
    }

    public int getPixelY(int row) {
        return this.getY() + row * this.tileSize;
    }

    public int getCols() {
        return this.columns;
    }

    public int getRows() {
        return this.rows;
    }

    public Identifier getTexture() {
        return this.texture;
    }

    public String getId() {
        return this.id;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        graphics.blit(RenderPipelines.GUI_TEXTURED, this.texture, this.getX(), this.getY(), this.textureU, this.textureV, this.getWidth(), this.getHeight(), this.textureWidth, this.textureHeight);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }

    public static PatternBuilder patternBuilder(char definedChar) {
        return new PatternBuilder(definedChar);
    }

    /**
     * @author Mr. GodDavid
     * @since 12/27/2026
     */
    public record BlockTile(int x, int y) {

        public BlockTile {
            if (x < 0 || y < 0) {
                ErrorMessageBuilder.infoAndThrow(this.getClass(), "Block tile coordinates cannot be negative!");
            }
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 12/27/2026
     */
    public static class PatternBuilder {
        private final String[] patterns;
        private final char definedChar;
        private int line;

        public PatternBuilder(char definedChar) {
            this.patterns = new String[5];
            this.definedChar = definedChar;
            this.line = 0;
        }

        public PatternBuilder pattern(@NonNull String pattern) {
            if (line > 5) {
                ErrorMessageBuilder.infoAndThrow(this.getClass(), "You cannot call [pattern: (@NonNull String pattern)] more than 5 times!");
            }
            this.isValidLine(pattern);
            this.patterns[line++] = pattern;
            return this;
        }

        private void isValidLine(String pattern) {
            if (pattern.contains("\n")) {
                ErrorMessageBuilder.infoAndThrow(PatternBuilder.class, "Patterns cannot have multiple lines!");
            }
            if (pattern.length() > 5) {
                ErrorMessageBuilder.infoAndThrow(PatternBuilder.class, "Pattern cannot have more than 5 characters!");
            }
            if (!pattern.contains(this.definedChar + "")) {
                ErrorMessageBuilder.infoAndThrow(PatternBuilder.class, "Pattern doesn't contain defined character: [" + this.definedChar + "]!");
            }

            char[] chars = pattern.toCharArray();
            for (int i = 1; i < pattern.length(); i++) {
                char prev = chars[i - 1];
                char curr = chars[i];
                if (prev != '#' && curr != '#') {
                    if (prev != curr) {
                        ErrorMessageBuilder.infoAndThrow(PatternBuilder.class, "Invalid pattern character!");
                    }
                }
            }
        }

        public List<BlockTile> build() {
            List<BlockTile> tiles = Lists.newArrayList();
            for (int row = 0; row < this.line; row++) {
                char[] chars = this.patterns[row].toCharArray();
                for (int col = 0; col < chars.length; col++) {
                    if (chars[col] == this.definedChar) {
                        tiles.add(new BlockTile(col, row));
                    }
                }
            }
            return tiles;
        }
    }
}
