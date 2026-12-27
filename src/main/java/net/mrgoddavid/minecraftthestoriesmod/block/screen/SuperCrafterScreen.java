package net.mrgoddavid.minecraftthestoriesmod.block.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.mrgoddavid.minecraftthestoriesmod.block.abstraction.MtsBlockAbstractScreen;
import net.mrgoddavid.minecraftthestoriesmod.block.menu.SuperCrafterMenu;
import net.mrgoddavid.minecraftthestoriesmod.gui.components.DraggableWidget;
import net.mrgoddavid.minecraftthestoriesmod.gui.components.DraggableWidgetGroup;

import java.util.Map;

import static net.mrgoddavid.minecraftthestoriesmod.registries.MtsScreenTextures.*;

/**
 * Screen of Super Crafter.
 *
 * @author Mr. GodDavid
 * @since 8/26/2026
 */
public class SuperCrafterScreen extends MtsBlockAbstractScreen<SuperCrafterMenu> {

    private final DraggableWidgetGroup group = new DraggableWidgetGroup();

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
        Map<String, DraggableWidgetGroup.WidgetPositions.Position> positions = DraggableWidgetGroup.WidgetPositions.load();
        createDraggableWidget("input", positions, 0, 0);
        createDraggableWidget("output", positions, 60, 100);
        createDraggableWidget("fuel", positions, 120, 20);
    }

    private void createDraggableWidget(
            String id,
            Map<String, DraggableWidgetGroup.WidgetPositions.Position> positions,
            int defaultX,
            int defaultY
    ) {
        String idStr = "super_crafter." + id;
        DraggableWidgetGroup.WidgetPositions.Position position = positions.getOrDefault(idStr,
                new DraggableWidgetGroup.WidgetPositions.Position(defaultX, defaultY));
        DraggableWidget widget = new DraggableWidget(
                idStr,
                this.group,
                this.getLeftPos() + position.x(),
                this.getTopPos() + position.y(),
                20,
                20,
                Component.empty()
        );
        this.addRenderableWidget(widget);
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
