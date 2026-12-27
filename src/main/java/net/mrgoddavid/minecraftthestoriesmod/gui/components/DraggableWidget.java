package net.mrgoddavid.minecraftthestoriesmod.gui.components;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * @author Mr. GodDavid
 * @since 12/26/2026
 */
public class DraggableWidget extends AbstractWidget {

    private final DraggableWidgetGroup group;
    private double accumulatedX;
    private double accumulatedY;

    public DraggableWidget(String id, DraggableWidgetGroup group, int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
        this.group = group;
        this.accumulatedX = x;
        this.accumulatedY = y;
        this.group.add(id, this);
    }

    @Override
    protected void onDrag(MouseButtonEvent event, double dx, double dy) {
        this.group.drag(this, dx, dy);
    }

    public void moveBy(double dx, double dy) {
        this.accumulatedX += dx;
        this.accumulatedY += dy;
        this.setX((int) Math.round(this.accumulatedX));
        this.setY((int) Math.round(this.accumulatedY));
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        graphics.fill(this.getX(), this.getY(), this.getX() + this.getWidth(), this.getY() + this.getHeight(), 0xFFFFFFFF);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }
}
