package net.mrgoddavid.minecraftthestoriesmod.gui.components;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.mrgoddavid.minecraftthestoriesmod.MinecraftTheStoriesMod;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * @author Mr. GodDavid
 * @since 12/26/2026
 */
public class DraggableWidgetGroup {

    private static final int COLLISION_PADDING = 1;
    private final Map<String, DraggableWidget> widgets = Maps.newLinkedHashMap();
    private final Map<String, GridContainerWidget> containers = Maps.newLinkedHashMap();

    public void add(String id, DraggableWidget widget) {
        this.widgets.put(id, widget);
    }

    public void remove(String id) {
        this.widgets.remove(id);
    }

    public void clear() {
        this.widgets.clear();
    }

    public boolean isEmpty() {
        return this.widgets.isEmpty();
    }

    public void addContainer(GridContainerWidget container) {
        this.containers.put(container.getId(), container);
    }

    public void removeContainer(String id) {
        this.containers.remove(id);
    }

    public void clearContainers() {
        this.containers.clear();
    }

    public void savePositions(int originalX, int originalY) {
        Map<String, DraggableWidgetGroup.WidgetPositions.Position> positions = Maps.newHashMap();
        this.widgets.forEach((id, widget) -> {
            int relativeX = widget.getX() - originalX;
            int relativeY = widget.getY() - originalY;
            positions.put(id, new DraggableWidgetGroup.WidgetPositions.Position(relativeX, relativeY));
        });
        DraggableWidgetGroup.WidgetPositions.save(positions);
    }

    public void drag(DraggableWidget widget, double dx, double dy) {
        if (!this.widgets.containsValue(widget)) return;
        widget.moveBy(dx, dy);
        Set<DraggableWidget> processed = Sets.newHashSet();
        processed.add(widget);
        this.resolveCollisions(widget, dx, dy, processed);
    }

    public void release(DraggableWidget widget) {
        if (!widget.isGridBlock()) return;
        this.placeNearest(widget, widget.getX(), widget.getY());
    }

    public void placeNearest(DraggableWidget widget, int desiredX, int desiredY) {
        if (!widget.isGridBlock()) return;
        Placement best = null;
        long bestDistance = Long.MAX_VALUE;
        for (GridContainerWidget containerWidget : this.containers.values()) {
            for (int row = 0; row < containerWidget.getRows(); row++) {
                for (int col = 0; col < containerWidget.getCols(); col++) {
                    if (!this.canPlace(widget, containerWidget, col, row)) {
                        continue;
                    }

                    int targetX = containerWidget.getPixelX(col);
                    int targetY = containerWidget.getPixelY(row);
                    long dx = (long) targetX - desiredX;
                    long dy = (long) targetY - desiredY;
                    long distance = dx * dx + dy * dy;
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        best = new Placement(containerWidget, col, row);
                    }
                }
            }
        }
        if (best == null) {
            widget.restorePreviousPlacement();
            return;
        }

        widget.setGridPlacement(best.container(), best.col(), best.row());
        widget.savePreviousPlacement();
    }

    private boolean canPlace(DraggableWidget moving, GridContainerWidget container, int col, int row) {
        for (GridContainerWidget.BlockTile blockTile : moving.getOccupiedTiles()) {
            int targetCol = col + blockTile.x();
            int targetRow = row + blockTile.y();
            if (!container.contains(targetCol, targetRow)) {
                return false;
            }

            for (DraggableWidget other : this.widgets.values()) {
                if (other == moving || !other.isGridBlock()) continue;
                if (other.getGridContainer() != container) continue;

                for (GridContainerWidget.BlockTile otherTile : other.getOccupiedTiles()) {
                    int otherCol = other.getGridCol() + otherTile.x();
                    int otherRow = other.getGridRow() + otherTile.y();
                    if (targetCol == otherCol && targetRow == otherRow) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * @author Mr. GodDavid
     * @since 12/26/2026
     */
    private record Placement(GridContainerWidget container, int col, int row) {
    }

    private void resolveCollisions(DraggableWidget moving, double dx, double dy, Set<DraggableWidget> processed) {
        for (DraggableWidget other : this.widgets.values()) {
            if (processed.contains(other)) continue;
            if (other.isGridBlock()) continue;
            if (!DraggableWidgetGroup.overlaps(moving, other)) continue;

            int movingMaxX = moving.getX() + moving.getWidth();
            int movingMaxY = moving.getY() + moving.getHeight();
            int otherMaxX = other.getX() + other.getWidth();
            int otherMaxY = other.getY() + other.getHeight();
            int overlapX = Math.min(movingMaxX, otherMaxX) - Math.max(moving.getX(), other.getX());
            int overlapY = Math.min(movingMaxY, otherMaxY) - Math.max(moving.getY(), other.getY());
            double pushX = 0.0;
            double pushY = 0.0;
            if (overlapX <= overlapY) {
                int direction = Integer.compare(2 * other.getX() + other.getWidth(), 2 * moving.getX() + moving.getWidth());
                if (direction == 0) {
                    direction = dx >= 0 ? 1 : -1;
                }
                pushX = direction * (overlapX + COLLISION_PADDING);
            } else {
                int direction = Integer.compare(2 * other.getY() + other.getHeight(), 2 * moving.getY() + moving.getHeight());
                if (direction == 0) {
                    direction = dy >= 0 ? 1 : -1;
                }
                pushY = direction * (overlapY + COLLISION_PADDING);
            }
            processed.add(other);
            other.moveBy(pushX, pushY);
            this.resolveCollisions(other, pushX, pushY, processed);
        }
    }

    private static boolean overlaps(DraggableWidget a, DraggableWidget b) {
        int aMaxX = a.getX() + a.getWidth();
        int aMaxY = a.getY() + a.getHeight();
        int bMaxX = b.getX() + b.getWidth();
        int bMaxY = b.getY() + b.getHeight();
        return a.getX() < bMaxX && aMaxX > b.getX() && a.getY() < bMaxY && aMaxY > b.getY();
    }

    /**
     * @author Mr. GodDavid
     * @since 12/26/2026
     */
    public static class WidgetPositions {

        private static final Path FILE = FabricLoader.getInstance().getConfigDir()
                .resolve(MinecraftTheStoriesMod.MOD_ID)
                .resolve("widget_positions.json");

        /**
         * @author Mr. GodDavid
         * @since 12/26/2026
         */
        public record Position(int x, int y) {

            public static final Codec<Position> CODEC = RecordCodecBuilder.create(instance ->
                    instance.group(
                            Codec.INT.fieldOf("x").forGetter(Position::x),
                            Codec.INT.fieldOf("y").forGetter(Position::y)
                    ).apply(instance, Position::new));
        }

        public static final Codec<Map<String, Position>> CODEC = Codec.unboundedMap(Codec.STRING, Position.CODEC);

        private WidgetPositions() {
        }

        public static Map<String, WidgetPositions.Position> load() {
            if (!Files.exists(FILE)) return Maps.newHashMap();
            try {
                String json = Files.readString(FILE);
                return CODEC.parse(JsonOps.INSTANCE, JsonParser.parseString(json)).result().orElseGet(HashMap::new);
            } catch (IOException e) {
                ErrorMessageBuilder.infoAndThrow(DraggableWidgetGroup.WidgetPositions.class,
                        "Failed to load draggable widget positions.");
                throw new RuntimeException(e);
            }
        }

        public static void save(Map<String, WidgetPositions.Position> positions) {
            try {
                Files.createDirectories(FILE.getParent());
                var json = CODEC.encodeStart(JsonOps.INSTANCE, positions).getOrThrow();
                Files.writeString(FILE, json.toString());
            } catch (IOException e) {
                ErrorMessageBuilder.infoAndThrow(DraggableWidgetGroup.WidgetPositions.class,
                        "Failed to save draggable widget positions.");
                throw new RuntimeException(e);
            }
        }
    }
}
