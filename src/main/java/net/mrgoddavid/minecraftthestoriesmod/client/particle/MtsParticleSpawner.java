package net.mrgoddavid.minecraftthestoriesmod.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Timer;
import net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.RandomPulse;
import net.mrgoddavid.minecraftthestoriesmod.utils.list.MtsElementSets;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.util.*;

/**
 * Holds some designs of spawning particles. Users may also build custom location (rule) for spawning particles around
 * a living entity.
 *
 * @author Mr. GodDavid
 * @since 10/7/2026
 */
public final class MtsParticleSpawner {

    private static final float RANDOMNESS = 0.5f;
    private static final Map<EffectKey, Timer> PARTICLE_OPTIONS_TIMER_MAP = new HashMap<>();

    private MtsParticleSpawner() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    private static Timer getOrCreateTimer(final UUID entityUUID, final String effectId, final Timer initialTimer) {
        EffectKey key = new EffectKey(entityUUID, effectId);
        return PARTICLE_OPTIONS_TIMER_MAP.computeIfAbsent(key, ignored -> initialTimer);
    }

    /**
     * Spawn a particle at a point (x, y, z) in local space that is relative to the living entity.
     *
     * @param mc           an instance of Minecraft class.
     * @param pulse        random pulse.
     * @param particleType type of the particle.
     * @param entityUUID   entity's unique UUID.
     * @param effectId     a custom string id of this effect.
     * @param timer        custom timer.
     * @param renderState  entity's render state.
     * @param localX       x coordinate in the space that is relative to the living entity (spawner).
     * @param localY       y coordinate in the space that is relative to the living entity (spawner).
     * @param localZ       z coordinate in the space that is relative to the living entity (spawner).
     * @param randomness   a boolean flag that gives a bit randomness to the particles.
     */
    public static void point(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double localX,
            final double localY,
            final double localZ,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        if (mc.level == null) return;

        Timer effectTimer = getOrCreateTimer(entityUUID, effectId, timer);
        if (canSpawn(pulse, effectTimer, disableRandomPulse)) {
            RandomSource randomSource = mc.level.getRandom();
            double randomXOffset = Mth.randomBetween(randomSource, -RANDOMNESS, RANDOMNESS);
            double randomYOffset = Mth.randomBetween(randomSource, -RANDOMNESS, RANDOMNESS);
            double randomZOffset = Mth.randomBetween(randomSource, -RANDOMNESS, RANDOMNESS);

            mc.level.addParticle(
                    particleType,
                    renderState.x + localX + (randomness ? randomXOffset : 0.0d),
                    renderState.y + localY + (randomness ? randomYOffset : 0.0d),
                    renderState.z + localZ + (randomness ? randomZOffset : 0.0d),
                    0.0d, 0.0d, 0.0d
            );
            effectTimer.reset();
        }
    }

    public static void fillEquilibriumTriangle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectID,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final int density,
            final ParticleSpawnRules.EQUILIBRIUM_TRIANGLE_FILL_RULES rules,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        Timer effectTimer = getOrCreateTimer(entityUUID, effectID, timer);
        double step = size / (density + 1.0D);
        float halfBoundingBoxWidth = renderState.boundingBoxWidth / 2f;
        float minimumDistance = halfBoundingBoxWidth * halfBoundingBoxWidth * 1.5f;

        if (canSpawn(pulse, effectTimer, disableRandomPulse)) {
            switch (rules) {
                case FILL_EQUILIBRIUM_TRIANGLE_VERTEX ->
                        doFillPatternedEquilibriumTriangle(mc, pulse, particleType, renderState, yOffset, size, randomness, minimumDistance, step);
                case FILL_EQUILIBRIUM_TRIANGLE_CONTINUOUS ->
                        doFillPatternedEquilibriumContinuousTriangle(mc, pulse, particleType, renderState, yOffset, size, density, randomness, minimumDistance, step);
                default ->
                        ErrorMessageBuilder.infoAndThrowAtLivingEntity(renderState, ThrowReason.SWITCH_CASE_OUT_OF_SCOPE);
            }
            effectTimer.reset();
        }
    }

    private static void doFillPatternedEquilibriumContinuousTriangle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final int density,
            final boolean randomness,
            final float minimumDistance,
            final double step
    ) {
        for (double distance = minimumDistance; distance < size; distance += step) {
            doSpawnParticleInContinuousEquilibriumTriangle(mc, pulse, particleType, renderState, yOffset, distance, density, randomness);
        }
    }

    private static void doFillPatternedEquilibriumTriangle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness,
            final float minimumDistance,
            final double step
    ) {
        for (double distance = minimumDistance; distance < size; distance += step) {
            doSpawnParticleInEquilibriumTriangle(mc, pulse, particleType, renderState, yOffset, distance, randomness);
        }
    }

    public static void fillCircle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double radius,
            final int density,
            final ParticleSpawnRules.CIRCLE_FILL_RULES mode,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        Timer effectTimer = getOrCreateTimer(entityUUID, effectId, timer);
        double step = radius / (density + 1.0D);
        float halfBoundingBoxWidth = renderState.boundingBoxWidth / 2f;
        float minimumDistance = halfBoundingBoxWidth * halfBoundingBoxWidth * 1.5f;

        if (canSpawn(pulse, effectTimer, disableRandomPulse)) {
            switch (mode) {
                case FILL_CIRCLE_EIGHT_DIR ->
                        doFillPatternedEightDirCircle(mc, pulse, particleType, renderState, yOffset, radius, randomness, minimumDistance, step);
                case FILL_CIRCLE_SIXTEEN_DIR ->
                        doFillPatternedSixteenDirCircle(mc, pulse, particleType, renderState, yOffset, radius, randomness, minimumDistance, step);
                default ->
                        ErrorMessageBuilder.infoAndThrowAtLivingEntity(renderState, ThrowReason.SWITCH_CASE_OUT_OF_SCOPE);
            }
            effectTimer.reset();
        }
    }

    private static void doFillPatternedSixteenDirCircle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double radius,
            final boolean randomness,
            final float minimumDistance,
            final double step
    ) {
        doFillPatternedCircleInner(mc, pulse, particleType, renderState, Constants.ParticleSpawnOffsets.SIXTEEN_DIR_OFFSET, yOffset, radius, randomness, minimumDistance, step);
    }

    private static void doFillPatternedEightDirCircle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double radius,
            final boolean randomness,
            final float minimumDistance,
            final double step
    ) {
        doFillPatternedCircleInner(mc, pulse, particleType, renderState, Constants.ParticleSpawnOffsets.EIGHT_DIR_OFFSET, yOffset, radius, randomness, minimumDistance, step);
    }

    private static void doFillPatternedCircleInner(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final MtsElementSets.Pair<Double, Double>[] offsets,
            final double yOffset,
            final double radius,
            final boolean randomness,
            final float minimumDistance,
            final double step
    ) {
        for (double distance = minimumDistance; distance < radius; distance += step) {
            doSpawnParticleClusterPatternInner(mc, pulse, particleType, renderState, offsets, yOffset, distance, randomness);
        }
    }

    /**
     * Spawn particles in a triangular pattern.
     *
     * @param mc           instance of Minecraft.
     * @param randomPulse  randomly pulsing thing.
     * @param particleType type of particle.
     * @param renderState  contains information of the living entity in the center of the pattern.
     * @param yOffset      the height, relatives to the entity's world position, of the y position of the particles.
     * @param size         how large the pattern of the particle is.
     * @param times        the number of particles IN BETWEEN the two vertices.
     * @param vertexRule   the rule in which defines the coordinates of each vertex in the spawning pattern.
     * @param rules        spawning mode.
     * @param randomness   a boolean variable that controls whether the particle should have a bit of randomness while
     *                     spawning.
     * @apiNote If you are using the {@link ParticleSpawnRules.TRIANGLE_SPAWN_RULES#TRIANGLE_VERTEX} mode, fills
     * {@link Constants.Universal#DOUBLE_PLACEHOLDER} to the parameter "size" and
     * {@link Constants.Universal#INTEGER_PLACEHOLDER} to the parameter "times" since we don't need these two
     * parameters.
     */
    public static void triangle(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final int times,
            final VertexRule vertexRule,
            final ParticleSpawnRules.TRIANGLE_SPAWN_RULES rules,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        Timer effectTimer = getOrCreateTimer(entityUUID, effectId, timer);

        if (canSpawn(randomPulse, effectTimer,  disableRandomPulse)) {
            if (rules == ParticleSpawnRules.TRIANGLE_SPAWN_RULES.TRIANGLE_VERTEX) {
                doSpawnTriangleWithGivenVertices(mc, randomPulse, particleType, renderState, yOffset, 1, vertexRule, randomness);
            } else if (rules == ParticleSpawnRules.TRIANGLE_SPAWN_RULES.TRIANGLE_VERTEX_CONTINUOUS) {
                doSpawnParticleInContinuousNormalTriangle(mc, randomPulse, particleType, renderState, yOffset, size, vertexRule.buildRule(), times, randomness);
            }
            effectTimer.reset();
        }
    }

    private static void doSpawnTriangleWithGivenVertices(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final VertexRule vertexRule,
            final boolean randomness
    ) {
        MtsElementSets.Pair<Double, Double>[] vertices = vertexRule.buildRule();
        if (vertices.length > 3) {
            throw new IllegalArgumentException("Bad argument because trying to spawn a triangular pattern with more than three vertices! :( Current number of vertices: " + vertices.length);
        }
        doSpawnParticleClusterPatternInner(mc, randomPulse, particleType, renderState, vertexRule.buildRule(), yOffset, size, randomness);
    }

    public static void equilibriumTriangle(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final int times,
            final ParticleSpawnRules.EQUILIBRIUM_SPAWN_RULES rules,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        Timer effectTimer = getOrCreateTimer(entityUUID, effectId, timer);
        if (canSpawn(randomPulse, effectTimer,  disableRandomPulse)) {
            switch (rules) {
                case EQUILIBRIUM_TRIANGLE_VERTEX ->
                        doSpawnParticleInEquilibriumTriangle(mc, randomPulse, particleType, renderState, yOffset, size, randomness);
                case EQUILIBRIUM_TRIANGLE_CONTINUOUS ->
                        doSpawnParticleInContinuousEquilibriumTriangle(mc, randomPulse, particleType, renderState, yOffset, size, times, randomness);
                default ->
                        ErrorMessageBuilder.infoAndThrowAtLivingEntity(renderState, ThrowReason.SWITCH_CASE_OUT_OF_SCOPE);
            }
            effectTimer.reset();
        }
    }

    private static void doSpawnParticleInContinuousNormalTriangle(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final MtsElementSets.Pair<Double, Double>[] vertices,
            final int times,
            final boolean randomness
    ) {
        if (mc.level == null) return;
        if (vertices.length > 3) {
            throw new IllegalArgumentException("Bad argument because trying to spawn a triangular pattern with more than three vertices! :( Current number of vertices: " + vertices.length);
        }

        double centerX = renderState.x;
        double centerY = renderState.y;
        double centerZ = renderState.z;
        double randomX = randomness ? Mth.randomBetween(mc.level.getRandom(), -RANDOMNESS, RANDOMNESS) : 0.0d;
        double randomZ = randomness ? Mth.randomBetween(mc.level.getRandom(), -RANDOMNESS, RANDOMNESS) : 0.0d;
        for (int side = 0; side < 3; side++) {
            MtsElementSets.Pair<Double, Double> firstPoint = vertices[side];
            MtsElementSets.Pair<Double, Double> secondPoint = vertices[(side + 1) % 3];
            double dx = (secondPoint.first() - firstPoint.first()) * size;
            double dz = (secondPoint.second() - firstPoint.second()) * size;
            double xStep = dx / (times + 1d);
            double zStep = dz / (times + 1d);
            double xOffset = firstPoint.first() * size;
            double zOffset = firstPoint.second() * size;
            for (int point = 0; point <= times; point++) {
                if (randomPulse.isLock()) return;
                mc.level.addParticle(particleType,
                        centerX + xOffset + randomX,
                        centerY + yOffset,
                        centerZ + zOffset + randomZ,
                        0.0d, 0.0d, 0.0d
                );
                xOffset += xStep;
                zOffset += zStep;
            }
        }
    }

    private static void doSpawnParticleInContinuousEquilibriumTriangle(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final int times,
            final boolean randomness
    ) {
        doSpawnParticleInContinuousNormalTriangle(mc, randomPulse, particleType, renderState, yOffset, size, Constants.ParticleSpawnOffsets.EQUILIBRIUM_TRIANGLE_VERTEX_OFFSET, times, randomness);
    }

    private static void doSpawnParticleInEquilibriumTriangle(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness
    ) {

        doSpawnParticleClusterPatternInner(mc, randomPulse, particleType, renderState, Constants.ParticleSpawnOffsets.EQUILIBRIUM_TRIANGLE_VERTEX_OFFSET, yOffset, size, randomness);
    }

    public static void square(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final ParticleSpawnRules.SQUARE_SPAWN_RULES rules,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        square(mc, pulse, particleType, entityUUID, effectId, timer, renderState, yOffset, size, 1, rules, randomness, disableRandomPulse);
    }

    /**
     * Spawn particles in a square pattern.
     *
     * @param mc           instance of Minecraft.
     * @param pulse        randomly pulsing thing.
     * @param particleType type of particle.
     * @param renderState  contains information of the living entity in the center of the pattern.
     * @param yOffset      the height, relatives to the entity's world position, of the y position of the particles.
     * @param size         how large the pattern of the particle is.
     * @param times        the number of particles IN BETWEEN the two vertices.
     * @param rules         spawning mode.
     * @param randomness   a boolean variable that controls whether the particle should have a bit of randomness while
     *                     spawning.
     */
    public static void square(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final int times,
            final ParticleSpawnRules.SQUARE_SPAWN_RULES rules,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        Timer effectTimer = getOrCreateTimer(entityUUID, effectId, timer);
        if (canSpawn(pulse, effectTimer, disableRandomPulse)) {
            switch (rules) {
                case SQUARE_CORNER_DIR ->
                        doSpawnSquareCornerParticle(mc, pulse, particleType, renderState, yOffset, size, randomness);
                case SQUARE_EIGHT_PARTICLES_DIR ->
                        doSpawnSquareEightParticle(mc, pulse, particleType, renderState, yOffset, size, randomness);
                case SQUARE_SIDES_FILL_IN -> {
                    if (times <= 0) {
                        throw new IllegalArgumentException("Trying to spawn 0 particles per one side using continuous spawning. " +
                                "Times under continuous mode: [" + times + "] must be positive!");
                    }
                    doSpawnSquareFilledInSideParticle(mc, pulse, particleType, renderState, yOffset, size, times, randomness);
                }
                default -> {
                    ErrorMessageBuilder.infoAndThrowAtLivingEntity(renderState, ThrowReason.SWITCH_CASE_OUT_OF_SCOPE);
                }
            }
            effectTimer.reset();
        }
    }

    private static void doSpawnSquareFilledInSideParticle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final int times,
            final boolean randomness
    ) {
        doSpawnParticleContinuousSquarePatternInner(mc, pulse, particleType, renderState, Constants.ParticleSpawnOffsets.SQUARE_CORNER_OFFSET, yOffset, size, times, randomness);
    }

    private static void doSpawnSquareEightParticle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness
    ) {
        doSpawnParticleClusterPatternInner(mc, pulse, particleType, renderState, Constants.ParticleSpawnOffsets.SQUARE_EIGHT_PARTICLE_OFFSET, yOffset, size, randomness);
    }

    private static void doSpawnSquareCornerParticle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness
    ) {
        doSpawnParticleClusterPatternInner(mc, pulse, particleType, renderState, Constants.ParticleSpawnOffsets.SQUARE_CORNER_OFFSET, yOffset, size, randomness);
    }

    /**
     * Spawn particles in a circular pattern.
     *
     * @param mc           instance of Minecraft.
     * @param pulse        randomly pulsing thing.
     * @param particleType type of particle.
     * @param renderState  contains information of the living entity in the center of the pattern.
     * @param yOffset      the height, relatives to the entity's world position, of the y position of the particles.
     * @param radius       how large the pattern of the particle is.
     * @param rules        spawning mode.
     * @param randomness   a boolean variable that controls whether the particle should have a bit of randomness while
     *                     spawning.
     */
    public static void circle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double radius,
            final ParticleSpawnRules.CIRCLE_SPAWN_RULES rules,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        Timer effectTimer = getOrCreateTimer(entityUUID, effectId, timer);
        if (canSpawn(pulse, effectTimer, disableRandomPulse)) {
            switch (rules) {
                case CIRCLE_EIGHT_DIR ->
                        doSpawnEightDirParticle(mc, pulse, particleType, renderState, yOffset, radius, randomness);
                case CIRCLE_SIXTEEN_DIR ->
                        doSpawnSixteenDirParticle(mc, pulse, particleType, renderState, yOffset, radius, randomness);
                default -> {
                    ErrorMessageBuilder.infoAndThrowAtLivingEntity(renderState, ThrowReason.SWITCH_CASE_OUT_OF_SCOPE);
                }
            }
            effectTimer.reset();
        }
    }

    private static void doSpawnSixteenDirParticle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double radius,
            final boolean randomness
    ) {
        doSpawnParticleClusterPatternInner(mc, pulse, particleType, renderState, Constants.ParticleSpawnOffsets.SIXTEEN_DIR_OFFSET, yOffset, radius, randomness);
    }

    private static void doSpawnEightDirParticle(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double radius,
            final boolean randomness
    ) {
        doSpawnParticleClusterPatternInner(mc, pulse, particleType, renderState, Constants.ParticleSpawnOffsets.EIGHT_DIR_OFFSET, yOffset, radius, randomness);
    }

    private static void doSpawnParticleContinuousSquarePatternInner(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final MtsElementSets.Pair<Double, Double>[] squareCornerOffset,
            final double yOffset,
            final double size,
            final int countOfPointPerSide,
            final boolean randomness
    ) {
        if (mc.level == null) return;
        if (countOfPointPerSide <= 0) return;

        double randomX = Mth.randomBetween(mc.level.getRandom(), -RANDOMNESS, RANDOMNESS);
        double randomZ = Mth.randomBetween(mc.level.getRandom(), -RANDOMNESS, RANDOMNESS);

        double centerX = renderState.x;
        double centerY = renderState.y;
        double centerZ = renderState.z;
        double step = size * 2 / ((double) (countOfPointPerSide + 1));

        for (int side = 0; side < 4; side++) {
            if (pulse.isLock()) return;
            // include the corner. (corner is the starting point of each side.)
            double xOffset = squareCornerOffset[side].first() * size;
            double zOffset = squareCornerOffset[side].second() * size;
            for (int point = 0; point <= countOfPointPerSide; point++) { // never uses the "point", it just serves the iteration purpose
                switch (side) {
                    case 0 -> zOffset -= step;
                    case 1 -> xOffset -= step;
                    case 2 -> zOffset += step;
                    case 3 -> xOffset += step;
                    default ->
                            ErrorMessageBuilder.infoAndThrowAtLivingEntity(renderState, ThrowReason.SWITCH_CASE_OUT_OF_SCOPE);
                }

                mc.level.addParticle(particleType,
                        centerX + xOffset + (randomness ? randomX : 0.0d),
                        centerY + yOffset,
                        centerZ + zOffset + (randomness ? randomZ : 0.0d),
                        0.0d, 0.0d, 0.0d
                );
            }
        }
    }

    private static void doSpawnParticleClusterPatternInner(
            final Minecraft mc,
            final RandomPulse pulse,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final MtsElementSets.Pair<Double, Double>[] offsetPresets,
            final double yOffset,
            final double size,
            final boolean randomness
    ) {
        if (mc.level == null) return;

        double randomX = Mth.randomBetween(mc.level.getRandom(), -RANDOMNESS, RANDOMNESS);
        double randomZ = Mth.randomBetween(mc.level.getRandom(), -RANDOMNESS, RANDOMNESS);

        double centerX = renderState.x;
        double centerY = renderState.y + yOffset;
        double centerZ = renderState.z;

        for (MtsElementSets.Pair<Double, Double> offsetXZCoordinate : offsetPresets) {
            if (pulse.isLock()) return;
            mc.level.addParticle(particleType,
                    centerX + offsetXZCoordinate.first() * size + (randomness ? randomX : 0.0d),
                    centerY,
                    centerZ + offsetXZCoordinate.second() * size + (randomness ? randomZ : 0.0d),
                    0.0d, 0.0d, 0.0d);
        }
    }

    /**
     * Allows user to build custom vertices of spawning particles.
     *
     * @return the rule for spawning particles around a living entity.
     */
    public static VertexRuleBuilder vertexRuleBuilder() {
        return new VertexRuleBuilder();
    }

    private static boolean canSpawn(RandomPulse pulse, Timer timer, boolean disableRandomPulse) {
        if (!disableRandomPulse) {
            if (pulse.isLock()) return false;
        }
        return timer.pass(Timer.Criterion.ALWAYS_TRUE);
    }

    /**
     * @author Mr. GodDavid
     * @since 10/13/2026
     */
    @FunctionalInterface
    public interface VertexRule {

        MtsElementSets.Pair<Double, Double>[] buildRule();
    }

    /**
     * @author Mr. GodDavid
     * @since 10/13/2026
     */
    public static final class VertexRuleBuilder {

        private final List<MtsElementSets.Pair<Double, Double>> offsetVertices;

        private VertexRuleBuilder() {
            offsetVertices = new ArrayList<>();
        }

        public VertexRuleBuilder add(double x, double z) {
            this.offsetVertices.add(new MtsElementSets.Pair<>(x, z));
            return this;
        }

        @SuppressWarnings("unchecked")
        public MtsElementSets.Pair<Double, Double>[] build() {
            return offsetVertices.toArray(new MtsElementSets.Pair[0]);
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 10/13/2026
     */
    private record EffectKey(UUID entityUUID, String effectId) {
    }
}
