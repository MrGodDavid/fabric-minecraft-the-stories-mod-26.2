package net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail;

import net.minecraft.world.phys.Vec3;

/**
 * @author Mr. GodDavid
 * @since 12/25/2026
 */
public record TrailPoint(Vec3 position, long tick) {

    public float getAlpha(float currentTick, long lifetimeTick) {
        float age = (currentTick - this.tick) / lifetimeTick;
        return Math.max(0.0F, 1.0F - age);
    }
}
