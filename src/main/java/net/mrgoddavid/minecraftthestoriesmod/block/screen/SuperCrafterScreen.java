package net.mrgoddavid.minecraftthestoriesmod.block.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.mrgoddavid.minecraftthestoriesmod.block.abstraction.MtsBlockAbstractScreen;
import net.mrgoddavid.minecraftthestoriesmod.block.menu.SuperCrafterMenu;
import net.mrgoddavid.minecraftthestoriesmod.gui.components.DraggableWidget;
import net.mrgoddavid.minecraftthestoriesmod.gui.components.DraggableWidgetGroup;
import net.mrgoddavid.minecraftthestoriesmod.gui.components.GridContainerWidget;
import net.mrgoddavid.minecraftthestoriesmod.registries.MtsWidgetTextures;

import java.util.List;
import java.util.Map;

import static net.mrgoddavid.minecraftthestoriesmod.registries.MtsScreenTextures.*;

/**
 * Screen of Super Crafter.
 *
 * @author Mr. GodDavid
 * @since 8/26/2026
 */
public class SuperCrafterScreen extends MtsBlockAbstractScreen<SuperCrafterMenu> {

    private static final int TILE_SIZE = 12;
    private static final int LEFT_GRID_X = 8;
    private static final int LEFT_GRID_Y = 20;
    private static final int CENTER_GRID_X = 60;
    private static final int CENTER_GRID_Y = 20;
    private final DraggableWidgetGroup group = new DraggableWidgetGroup();
    private GridContainerWidget storageContainer;
    private GridContainerWidget craftingContainer;

    public SuperCrafterScreen(SuperCrafterMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 181);
    }

    @Override
    protected void init() {
        if (!this.group.isEmpty()) {
            this.group.savePositions(this.getLeftPos(), this.getTopPos());
        }

        super.init();
        this.group.clear();
        this.group.clearContainers();

        Map<String, DraggableWidgetGroup.WidgetPositions.Position> positions = DraggableWidgetGroup.WidgetPositions.load();
        this.createContainers();
        this.createDraggableBlock("input", this.storageContainer, 0, 0, List.of(new GridContainerWidget.BlockTile(0, 0)), positions);
        this.createDraggableBlock("output", this.craftingContainer, 0, 0, List.of(new GridContainerWidget.BlockTile(0, 0)), positions);
        this.createDraggableBlock("fuel", this.storageContainer, 1, 0, List.of(new GridContainerWidget.BlockTile(0, 0)), positions);
        this.createDraggableBlock("l_shaped", this.craftingContainer, 0, 1,
                GridContainerWidget.patternBuilder('@')
                        .pattern("@####")
                        .pattern("@@@##")
                        .build(),
                positions);
    }

    private void createContainers() {
        this.storageContainer = new GridContainerWidget(
                "left",
                this.getLeftPos() + LEFT_GRID_X,
                this.getTopPos() + LEFT_GRID_Y,
                3, 10, TILE_SIZE,
                MtsWidgetTextures.STORY_BOOK_PAGE_BACKWARD,
                0, 0, 36, 120
        );
        this.craftingContainer = new GridContainerWidget(
                "center",
                this.getLeftPos() + CENTER_GRID_X,
                this.getTopPos() + CENTER_GRID_Y,
                5, 5, TILE_SIZE,
                MtsWidgetTextures.STORY_BOOK_PAGE_BACKWARD_HIGHLIGHTED,
                0, 0, 60, 60
        );
        this.group.addContainer(this.storageContainer);
        this.group.addContainer(this.craftingContainer);
        this.addRenderableWidget(this.storageContainer);
        this.addRenderableWidget(this.craftingContainer);
    }

    private void createDraggableBlock(
            String id,
            GridContainerWidget initialContainer,
            int initialCol,
            int initialRow,
            List<GridContainerWidget.BlockTile> shape,
            Map<String, DraggableWidgetGroup.WidgetPositions.Position> positions
    ) {
        String widgetID = "super_crafter." + id;
        DraggableWidgetGroup.WidgetPositions.Position saved = positions.get(widgetID);
        int defaultX = initialContainer.getPixelX(initialCol);
        int defaultY = initialContainer.getPixelY(initialRow);
        int desiredX = saved == null ? defaultX : this.getLeftPos() + saved.x();
        int desiredY = saved == null ? defaultY : this.getTopPos() + saved.y();
        DraggableWidget widget = new DraggableWidget(
                widgetID,
                this.group,
                initialContainer,
                initialCol,
                initialRow,
                shape,
                Component.empty()
        );
        this.addRenderableWidget(widget);
        this.group.placeNearest(widget, desiredX, desiredY);
    }

    @Override
    public void removed() {
        this.group.savePositions(this.getLeftPos(), this.getTopPos());
        super.removed();
    }

    /**
     * Put the identifier of this block entity's screen here.
     *
     * @return the identifier of the screen texture of this custom block.
     */
    @Override
    protected Identifier registerScreenTexture() {
        return SUPER_CRAFTER_GUI;
    }
}
