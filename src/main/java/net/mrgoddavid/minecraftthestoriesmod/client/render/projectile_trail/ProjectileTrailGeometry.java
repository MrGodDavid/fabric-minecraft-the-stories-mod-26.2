package net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail;

import net.minecraft.world.phys.Vec3;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import org.jspecify.annotations.Nullable;

/**
 * @author Mr. GodDavid
 * @since 12/25/2026
 */
public class ProjectileTrailGeometry {

    /**
     * @author Mr. GodDavid
     * @since 12/25/2026
     */
    public record Quad(Vec3 firstLeft, Vec3 firstRight, Vec3 secondLeft, Vec3 secondRight) {
    }

    public static ProjectileTrailGeometry.@Nullable Quad createQuad(Vec3 first, Vec3 second, Vec3 cameraPosition, double ribbonWidth) {
        Vec3 direction = second.subtract(first);
        if (direction.lengthSqr() < 1.0E-08) return null;
        Vec3 midpoint = first.add(second).scale(0.5D);
        Vec3 towardsCamera = cameraPosition.subtract(midpoint);
        Vec3 right = direction.cross(towardsCamera);
        if (right.lengthSqr() < 1.0E-8) return null;
        right = right.normalize().scale(ribbonWidth * 0.5D);
        return new ProjectileTrailGeometry.Quad(first.subtract(right), first.add(right), second.add(right), second.subtract(right));
    }

    private ProjectileTrailGeometry() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
