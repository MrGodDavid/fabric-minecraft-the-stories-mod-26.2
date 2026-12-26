package net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail;

import com.google.common.collect.Queues;
import net.minecraft.world.phys.Vec3;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;

import java.util.Deque;
import java.util.List;

/**
 * @author Mr. GodDavid
 * @since 12/25/2026
 */
public class ProjectileTrail {

    private static final int LIFETIME_TICKS = 10;
    private final Deque<TrailPoint> points = Queues.newArrayDeque();
    private final int color;

    public ProjectileTrail(int color) {
        this.color = color;
    }

    public void add(Vec3 position, long currentTick) {
        this.points.addLast(new TrailPoint(position, currentTick));
        this.removeExpired(currentTick);
    }

    public void removeExpired(long currentTick) {
        while (!this.points.isEmpty()) {
            TrailPoint oldest = this.points.peekFirst();
            if (currentTick - oldest.tick() < LIFETIME_TICKS) {
                break;
            }
            this.points.removeFirst();
        }
    }

    public boolean isExpired() {
        return this.points.isEmpty();
    }

    public List<TrailPoint> getPoints() {
        return List.copyOf(this.points);
    }

    public int getRed() {
        return MathUtils.rgbToRed(this.color);
    }

    public int getGreen() {
        return MathUtils.rgbToGreen(this.color);
    }

    public int getBlue() {
        return MathUtils.rgbToBlue(this.color);
    }
}
