package net.mrgoddavid.minecraftthestoriesmod.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.MtsParticlePatterns;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.ParticlePattern;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.ParticleVertex;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnController;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.layout.MtsParticleLayout;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.layout.ParticleLayouts;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.layout.ParticleSpawnMode;
import net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.RandomPulse;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Timer;

import java.util.*;

/**
 * @author Mr. GodDavid
 * @since 12/15/2026
 */
public final class MtsParticleSpawner {

    private static final ParticleSpawnController CONTROLLER = new ParticleSpawnController();

    private MtsParticleSpawner() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    public static void point(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double localX,
            final double localY,
            final double localZ,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        validateCommon(mc, randomPulse, particleType, entityUUID, effectId, timer, renderState);
        Objects.requireNonNull(randomPulse);
        if (mc.level == null) return;
        CONTROLLER.spawnParticle(
                entityUUID,
                effectId,
                timer,
                randomPulse,
                disableRandomPulse,
                () -> {
                    ParticleSpawnContext spawnContext = new ParticleSpawnContext(
                            mc,
                            particleType,
                            renderState,
                            randomPulse,
                            0.0,
                            randomnessMode
                    );
                    spawnContext.spawn(localX, localY, localZ);
                }
        );
    }

    public static void point(
            final Minecraft mc,
            final RandomPulse randomP,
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
        point(
                mc,
                randomP,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                localX,
                localY,
                localZ,
                randomness
                        ? ParticleSpawnContext.RandomnessMode.PER_PARTICLE
                        : ParticleSpawnContext.RandomnessMode.NONE,
                disableRandomPulse
        );
    }

    public static void polygon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final MtsParticleLayout layout,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        validateCommon(mc, randomPulse, particleType, entityUUID, effectId, timer, renderState);
        Objects.requireNonNull(layout);
        Objects.requireNonNull(randomnessMode);
        if (mc.level == null) return;
        CONTROLLER.spawnParticle(
                entityUUID,
                effectId,
                timer,
                randomPulse,
                disableRandomPulse,
                () -> {
                    ParticleSpawnContext spawnContext = new ParticleSpawnContext(
                            mc,
                            particleType,
                            renderState,
                            randomPulse,
                            yOffset,
                            randomnessMode
                    );
                    ParticleLayouts.spawnParticle(spawnContext, layout, size);
                }
        );
    }

    public static void polygon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final MtsParticleLayout layout,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        polygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                layout,
                randomness
                        ? ParticleSpawnContext.RandomnessMode.PER_PARTICLE
                        : ParticleSpawnContext.RandomnessMode.NONE,
                disableRandomPulse
        );
    }

    public static void regularPolygon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final int sides,
            final MtsParticleLayout layout,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        Objects.requireNonNull(layout);
        ParticlePattern pattern = MtsParticlePatterns.createRegularPolygon(sides);
        if (!pattern.equals(layout.pattern())) {
            ErrorMessageBuilder.infoAndThrow(MtsParticleSpawner.class, "The supplied layout must use the requested regular polygon.");
        }
        polygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                layout,
                randomness,
                disableRandomPulse
        );
    }

    public static void fillPolygon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final ParticlePattern pattern,
            final int particleCount,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        if (particleCount < 0) {
            ErrorMessageBuilder.infoAndThrow(MtsParticleSpawner.class, "[fillPolygon()] The supplied particle " +
                    "count must not be negative.");
        }
        Objects.requireNonNull(pattern, "pattern cannot be null!");
        Objects.requireNonNull(randomnessMode, "randomnessMode cannot be null!");
        validateCommon(mc, randomPulse, particleType, entityUUID, effectId, timer, renderState);
        CONTROLLER.spawnParticle(
                entityUUID,
                effectId,
                timer,
                randomPulse,
                disableRandomPulse,
                () -> {
                    if (mc.level == null) return;
                    RandomSource randomSource = mc.level.getRandom();
                    ParticleSpawnContext spawnContext = new ParticleSpawnContext(
                            mc,
                            particleType,
                            renderState,
                            randomPulse,
                            yOffset,
                            randomnessMode
                    );
                    final int vertexCount = pattern.vertexCount();
                    double minimumZ = Double.POSITIVE_INFINITY;
                    double maximumZ = Double.NEGATIVE_INFINITY;
                    double polygonArea = 0.0D;
                    for (int i = 0; i < vertexCount; i++) {
                        final ParticleVertex current = pattern.vertex(i);
                        final ParticleVertex next = pattern.nextVertex(i);
                        minimumZ = Math.min(minimumZ, current.z());
                        maximumZ = Math.max(maximumZ, current.z());
                        polygonArea += current.x() * next.z() - next.x() * current.z();
                    }
                    if (Math.abs(polygonArea) <= 1.0E-12D || maximumZ <= minimumZ) return;
                    final double[] intersections = new double[vertexCount];
                    for (int particle = 0; particle < vertexCount; particle++) {
                        final double z = minimumZ + randomSource.nextDouble() * (maximumZ - minimumZ);
                        int intersectionCount = 0;
                        for (int i = 0; i < vertexCount; i++) {
                            final ParticleVertex first = pattern.vertex(i);
                            final ParticleVertex second = pattern.nextVertex(i);
                            if ((first.z() > z) != (second.z() > z)) {
                                final double intersectionX = first.x() + (z - first.z()) * (second.x() - first.x()) / (second.z() - first.z());
                                intersections[intersectionCount++] = intersectionX;
                            }
                        }
                        if (intersectionCount < 2 || intersectionCount % 2 != 0) continue;
                        Arrays.sort(intersections, 0, intersectionCount);
                        double totalWidth = 0.0D;
                        for (int i = 0; i < intersectionCount; i += 2) {
                            totalWidth += intersections[i + 1] - intersections[i];
                        }
                        if (totalWidth <= 0.0D) continue;
                        double selectedWidth = randomSource.nextDouble() * totalWidth;
                        double x = 0.0D;
                        boolean foundInterval = false;
                        for (int i = 0; i < intersectionCount; i += 2) {
                            final double left = intersections[i];
                            final double right = intersections[i + 1];
                            final double width = right - left;
                            if (selectedWidth < width) {
                                x = left + selectedWidth;
                                foundInterval = true;
                                break;
                            }
                            selectedWidth -= width;
                        }
                        if (!foundInterval) continue;
                        spawnContext.spawn(x * size, 0.0D, z * size);
                    }
                }
        );
    }

    public static void fillEquilibriumTriangle(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final int size,
            final int particleCount,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        fillPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                MtsParticlePatterns.EQUILIBRIUM_TRIANGLE,
                particleCount,
                randomnessMode,
                disableRandomPulse
        );
    }

    public static void fillSquare(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final int size,
            final int particleCount,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        fillPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                MtsParticlePatterns.SQUARE,
                particleCount,
                randomnessMode,
                disableRandomPulse
        );
    }

    public static void fillPentagon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final int size,
            final int particleCount,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        fillPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                MtsParticlePatterns.PENTAGON,
                particleCount,
                randomnessMode,
                disableRandomPulse
        );
    }

    public static void fillHexagon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final int size,
            final int particleCount,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        fillPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                MtsParticlePatterns.HEXAGON,
                particleCount,
                randomnessMode,
                disableRandomPulse
        );
    }

    public static void fillHeptagon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final int size,
            final int particleCount,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        fillPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                MtsParticlePatterns.HEPTAGON,
                particleCount,
                randomnessMode,
                disableRandomPulse
        );
    }

    public static void fillOctagon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final int size,
            final int particleCount,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        fillPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                MtsParticlePatterns.OCTAGON,
                particleCount,
                randomnessMode,
                disableRandomPulse
        );
    }

    public static void fillCircle(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double radius,
            final int particleCount,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        if (particleCount < 0) {
            ErrorMessageBuilder.infoAndThrow(MtsParticleSpawner.class, "[fillCircle()] The supplied particle " +
                    "count must not be negative.");
        }
        validateCommon(mc, randomPulse, particleType, entityUUID, effectId, timer, renderState);
        CONTROLLER.spawnParticle(
                entityUUID,
                effectId,
                timer,
                randomPulse,
                disableRandomPulse,
                () -> {
                    if (mc.level == null) return;
                    RandomSource randomSource = mc.level.getRandom();
                    ParticleSpawnContext spawnContext = new ParticleSpawnContext(
                            mc,
                            particleType,
                            renderState,
                            randomPulse,
                            yOffset,
                            randomnessMode
                    );
                    for (int i = 0; i < particleCount; i++) {
                        final double angle = randomSource.nextDouble() * Mth.TWO_PI;
                        double distance = radius * Math.sqrt(randomSource.nextDouble());
                        double x = Math.cos(angle) * distance;
                        double z = Math.sin(angle) * distance;
                        spawnContext.spawn(x, 0.0, z);
                    }
                }
        );
    }

    public static void circle(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double radius,
            final int resolution,
            final ParticleSpawnMode mode,
            final int density,
            final ParticleSpawnContext.RandomnessMode randomnessMode,
            final boolean disableRandomPulse
    ) {
        ParticlePattern circlePattern = MtsParticlePatterns.createRegularPolygon(resolution);
        final MtsParticleLayout layout = switch (mode) {
            case VERTICES -> MtsParticleLayout.vertices(circlePattern);
            case EDGES -> MtsParticleLayout.edges(circlePattern, density);
            case CONCENTRIC_VERTICES -> MtsParticleLayout.concentricVertices(circlePattern, 0.2, 0.1);
            case CONCENTRIC_EDGES -> MtsParticleLayout.concentricEdges(circlePattern, density, 0.2, 0.1);
        };
        polygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                radius,
                layout,
                randomnessMode,
                disableRandomPulse
        );
    }

    public static void regularOctagon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        regularPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                ParticleLayouts.REGULAR_OCTAGON.pattern().vertexCount(),
                ParticleLayouts.REGULAR_OCTAGON,
                randomness,
                disableRandomPulse
        );
    }

    public static void regularHeptagon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        regularPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                ParticleLayouts.REGULAR_HEPTAGON.pattern().vertexCount(),
                ParticleLayouts.REGULAR_HEPTAGON,
                randomness,
                disableRandomPulse
        );
    }

    public static void regularHexagon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        regularPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                ParticleLayouts.REGULAR_HEXAGON.pattern().vertexCount(),
                ParticleLayouts.REGULAR_HEXAGON,
                randomness,
                disableRandomPulse
        );
    }

    public static void regularPentagon(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        regularPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                ParticleLayouts.REGULAR_PENTAGON.pattern().vertexCount(),
                ParticleLayouts.REGULAR_PENTAGON,
                randomness,
                disableRandomPulse
        );
    }

    public static void square(
            final Minecraft mc,
            final RandomPulse randomPulse,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState,
            final double yOffset,
            final double size,
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        regularPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                ParticleLayouts.SQUARE.pattern().vertexCount(),
                ParticleLayouts.SQUARE,
                randomness,
                disableRandomPulse
        );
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
            final boolean randomness,
            final boolean disableRandomPulse
    ) {
        regularPolygon(
                mc,
                randomPulse,
                particleType,
                entityUUID,
                effectId,
                timer,
                renderState,
                yOffset,
                size,
                ParticleLayouts.EQUILIBRIUM_TRIANGLE.pattern().vertexCount(),
                ParticleLayouts.EQUILIBRIUM_TRIANGLE,
                randomness,
                disableRandomPulse
        );
    }

    public static void removeEntity(final UUID entityUUID) {
        CONTROLLER.removeEntity(entityUUID);
    }

    public static void removeEffect(final UUID entityUUID, final String effectId) {
        CONTROLLER.removeEffect(entityUUID, effectId);
    }

    public static void clearAll() {
        CONTROLLER.clear();
    }

    private static void validateCommon(
            final Minecraft mc,
            final RandomPulse randomP,
            final ParticleOptions particleType,
            final UUID entityUUID,
            final String effectId,
            final Timer timer,
            final LivingEntityRenderState renderState
    ) {
        Objects.requireNonNull(mc);
        Objects.requireNonNull(randomP);
        Objects.requireNonNull(particleType);
        Objects.requireNonNull(entityUUID);
        Objects.requireNonNull(effectId);
        Objects.requireNonNull(timer);
        Objects.requireNonNull(renderState);
        if (effectId.isBlank()) {
            ErrorMessageBuilder.infoAndThrow(MtsParticleSpawner.class, "effectID cannot be blank!");
        }
    }
}
