package net.mrgoddavid.minecraftthestoriesmod.gui.components;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author Mr. GodDavid
 * @since 12/26/2026
 */
public class DraggableWidget extends AbstractWidget {

    private final List<GridContainerWidget.BlockTile> occupiedTiles;
    private final DraggableWidgetGroup group;
    private double accumulatedX;
    private double accumulatedY;
    private GridContainerWidget container;
    private int gridCol;
    private int gridRow;
    private GridContainerWidget previousContainer;
    private int previousGridCol;
    private int previousGridRow;

    public DraggableWidget(String id, DraggableWidgetGroup group, int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
        this.group = group;
        this.occupiedTiles = List.of();
        this.accumulatedX = x;
        this.accumulatedY = y;
        this.group.add(id, this);
    }

    public DraggableWidget(
            String id,
            DraggableWidgetGroup group,
            GridContainerWidget container,
            int col,
            int row,
            List<GridContainerWidget.BlockTile> occupiedTiles,
            Component message
    ) {
        super(
                container.getPixelX(col),
                container.getPixelY(row),
                getShapedWidth(occupiedTiles) * container.getTileSize(),
                getShapedHeight(occupiedTiles) * container.getTileSize(),
                message
        );
        if (occupiedTiles == null || occupiedTiles.isEmpty()) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "A grid block must occupy at least one tile.");
        }
        Set<GridContainerWidget.BlockTile> uniqueTiles = new HashSet<>(occupiedTiles);
        if (uniqueTiles.size() != occupiedTiles.size()) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "A grid block cannot occupy the same tile more than once.");
        }

        this.group = group;
        this.occupiedTiles = List.copyOf(occupiedTiles);
        this.container = container;
        this.gridCol = col;
        this.gridRow = row;
        this.accumulatedX = this.getX();
        this.accumulatedY = this.getY();
        this.savePreviousPlacement();
        this.group.add(id, this);
    }

    private static int getShapedWidth(List<GridContainerWidget.BlockTile> tiles) {
        return tiles.stream().mapToInt(GridContainerWidget.BlockTile::x).max().orElse(0) + 1;
    }

    private static int getShapedHeight(List<GridContainerWidget.BlockTile> tiles) {
        return tiles.stream().mapToInt(GridContainerWidget.BlockTile::y).max().orElse(0);
    }

    public boolean isGridBlock() {
        return !this.occupiedTiles.isEmpty();
    }

    @Override
    protected void onDrag(MouseButtonEvent event, double dx, double dy) {
        this.group.drag(this, dx, dy);
    }

    @Override
    public void onRelease(MouseButtonEvent event) {
        super.onRelease(event);
        this.group.release(this);
    }

    public void moveBy(double dx, double dy) {
        this.accumulatedX += dx;
        this.accumulatedY += dy;
        this.setX((int) Math.round(this.accumulatedX));
        this.setY((int) Math.round(this.accumulatedY));
    }

    void moveTo(int x, int y) {
        this.accumulatedX = x;
        this.accumulatedY = y;
        this.setX(x);
        this.setY(y);
    }

    void setGridPlacement(GridContainerWidget container, int col, int row) {
        this.container = container;
        this.gridCol = col;
        this.gridRow = row;
        this.moveTo(container.getPixelX(col), container.getPixelY(row));
        this.setWidth(getShapedWidth(occupiedTiles) * container.getTileSize());
        this.setHeight(getShapedHeight(occupiedTiles) * container.getTileSize());
    }

    void savePreviousPlacement() {
        if (!this.isGridBlock()) return;
        this.previousContainer = this.container;
        this.previousGridCol = this.gridCol;
        this.previousGridRow = this.gridRow;
    }

    void restorePreviousPlacement() {
        if (this.previousContainer == null) return;
        this.setGridPlacement(this.previousContainer, this.previousGridCol, this.previousGridRow);
    }

    @Override
    public boolean isMouseOver(double mouseX, double mouseY) {
        if (!this.isGridBlock()) {
            return super.isMouseOver(mouseX, mouseY);
        }
        final int tileSize = this.container.getTileSize();
        for (GridContainerWidget.BlockTile tile : this.occupiedTiles) {
            double minX = this.getX() + tile.x() * tileSize;
            double minY = this.getY() + tile.y() * tileSize;
            double maxX = minX + tileSize;
            double maxY = minY + tileSize;
            if (mouseX >= minX && mouseX < maxX && mouseY >= minY && mouseY < maxY) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        if (!this.isGridBlock()) {
            graphics.fill(this.getX(), this.getY(), this.getX() + this.getWidth(), this.getY() + this.getHeight(), 0xFFFFFFFF);
            return;
        }
        final int tileSize = this.container.getTileSize();
        for (GridContainerWidget.BlockTile tile : this.occupiedTiles) {
            int x = this.getX() + tile.x() * tileSize;
            int y = this.getY() + tile.y() * tileSize;
            int maxX = x + tileSize;
            int maxY = y + tileSize;
            graphics.fill(x, y, maxX, maxY, 0xFFFFFFFF);
        }
    }

    public List<GridContainerWidget.BlockTile> getOccupiedTiles() {
        return this.occupiedTiles;
    }

    public GridContainerWidget getGridContainer() {
        return this.container;
    }

    public int getGridCol() {
        return this.gridCol;
    }

    public int getGridRow() {
        return this.gridRow;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }
}
