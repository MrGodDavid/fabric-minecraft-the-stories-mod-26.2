package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins;

import net.minecraft.world.entity.LivingEntity;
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
        if (!this.baseEntitySelectionCriterion(entity)) return false;
        double size = Math.sqrt(this.self().woodlinContext().getDoubleOrThrow(WoodlinContext.WOODLIN_ABILITY_USE_RADIUS_SQ));
        double woodlinX = this.self().getX();
        double woodlinZ = this.self().getZ();
        MtsNonnullElementSetLists.NonnullPairList<Double, Double> scaledPoints = MtsNonnullElementSetLists.NonnullPairList
                .asNonnullList(ListsOperator.operationMap(Arrays.stream(
                                Constants.ParticleSpawnOffsets.EQUILIBRIUM_TRIANGLE_VERTEX_OFFSET),
                        pointCoordinateX -> pointCoordinateX * size + woodlinX,
                        pointCoordinateZ -> pointCoordinateZ * size + woodlinZ
                ));
        return MathUtils.pointInsidePolygon(entity.position(), scaledPoints);
    }

    default boolean circularAOESelection(LivingEntity entity) {
        if (!this.baseEntitySelectionCriterion(entity)) return false;

        double dx = entity.getX() - this.self().getX();
        double dz = entity.getZ() - this.self().getZ();
        double distanceSq = dx * dx + dz * dz;
        return distanceSq <= this.self().woodlinContext().getDoubleOrThrow(WoodlinContext.WOODLIN_ABILITY_USE_RADIUS_SQ);
    }

    default boolean squareAOESelection(LivingEntity entity) {
        if (!this.baseEntitySelectionCriterion(entity)) return false;

        double size = Math.sqrt(this.self().woodlinContext().getDoubleOrThrow(WoodlinContext.WOODLIN_ABILITY_USE_RADIUS_SQ));
        double minX = Constants.ParticleSpawnOffsets.SQUARE_CORNER_OFFSET[2].first() * size;
        double minY = Constants.ParticleSpawnOffsets.SQUARE_CORNER_OFFSET[2].second() * size;
        double maxX = Constants.ParticleSpawnOffsets.SQUARE_CORNER_OFFSET[0].first() * size;
        double maxY = Constants.ParticleSpawnOffsets.SQUARE_CORNER_OFFSET[0].second() * size;
        double entityX = entity.getX();
        double entityZ = entity.getZ();

        boolean withinX = entityX >= minX && entityX <= maxX;
        boolean withinZ = entityZ >= minY && entityZ <= maxY;
        return withinX && withinZ;
    }

    private boolean baseEntitySelectionCriterion(LivingEntity entity) {
        double dy = Math.abs(entity.getY() - this.self().getY());
        // return dy < 0.0F || dy > 1.0F;
        return dy >= 0.0F && dy <= 1.0F;
    }
}
