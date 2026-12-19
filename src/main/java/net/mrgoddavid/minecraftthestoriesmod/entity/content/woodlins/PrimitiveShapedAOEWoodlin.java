package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins;

import net.minecraft.world.entity.LivingEntity;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.MtsParticlePatterns;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.ParticlePattern;
import net.mrgoddavid.minecraftthestoriesmod.utils.list.ListsOperator;
import net.mrgoddavid.minecraftthestoriesmod.utils.list.MtsNonnullElementSetLists;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import org.jspecify.annotations.NonNull;

import java.util.Arrays;

/**
 * @author Mr. GodDavid
 * @since 12/5/2026
 */
public interface PrimitiveShapedAOEWoodlin<T extends AbstractWoodlinEntity> {

    @NonNull T self();

    default boolean equilibriumTriangleAOESelection(LivingEntity entity) {
        return this.polygonAOESelection(entity,  MtsParticlePatterns.EQUILIBRIUM_TRIANGLE);
    }

    default boolean squareAOESelection(LivingEntity entity) {
        return this.polygonAOESelection(entity,  MtsParticlePatterns.SQUARE);
    }

    default boolean regularPentagonAOESelection(LivingEntity entity) {
        return this.polygonAOESelection(entity,  MtsParticlePatterns.PENTAGON);
    }

    default boolean regularHexagonAOESelection(LivingEntity entity) {
        return this.polygonAOESelection(entity,  MtsParticlePatterns.HEXAGON);
    }

    default boolean regularHeptagonAOESelection(LivingEntity entity) {
        return this.polygonAOESelection(entity,  MtsParticlePatterns.HEPTAGON);
    }

    default boolean regularOctagonAOESelection(LivingEntity entity) {
        return this.polygonAOESelection(entity,  MtsParticlePatterns.OCTAGON);
    }

    default boolean circularAOESelection(LivingEntity entity) {
        if (!this.baseEntitySelectionCriterion(entity)) return false;
        double dx = entity.getX() - this.self().getX();
        double dz = entity.getZ() - this.self().getZ();
        double distanceSq = dx * dx + dz * dz;
        return distanceSq <= this.self().woodlinContext().getDoubleOrThrow(WoodlinContext.WOODLIN_ABILITY_USE_RADIUS_SQ);
    }

    private boolean polygonAOESelection(LivingEntity entity, ParticlePattern pattern) {
        if (!this.baseEntitySelectionCriterion(entity)) return false;
        double woodlinX = this.self().getX();
        double woodlinZ = this.self().getZ();
        double size = Math.sqrt(this.self().woodlinContext().getDoubleOrThrow(WoodlinContext.WOODLIN_ABILITY_USE_RADIUS_SQ));
        return MathUtils.pointInsidePolygon(entity.position(), pattern.scale(size).translate(woodlinX, woodlinZ).vertices());
    }

    private boolean baseEntitySelectionCriterion(LivingEntity entity) {
        double dy = Math.abs(entity.getY() - this.self().getY());
        // return dy < 0.0F || dy > 1.0F;
        return dy >= 0.0F && dy <= 1.0F;
    }
}
