package net.mrgoddavid.minecraftthestoriesmod.client.particle.layout;

import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.MtsParticlePatterns;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.ParticlePattern;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.ParticleVertex;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.util.Objects;

/**
 * @author Mr. GodDavid
 * @since 12/15/2026
 */
public class ParticleLayouts {

    public static final MtsParticleLayout EQUILIBRIUM_TRIANGLE = MtsParticleLayout.edges(MtsParticlePatterns.EQUILIBRIUM_TRIANGLE, 4);
    public static final MtsParticleLayout SQUARE = MtsParticleLayout.edges(MtsParticlePatterns.SQUARE, 4);
    public static final MtsParticleLayout REGULAR_PENTAGON = MtsParticleLayout.edges(MtsParticlePatterns.PENTAGON, 4);
    public static final MtsParticleLayout REGULAR_HEXAGON = MtsParticleLayout.edges(MtsParticlePatterns.HEXAGON, 4);
    public static final MtsParticleLayout REGULAR_HEPTAGON = MtsParticleLayout.edges(MtsParticlePatterns.HEPTAGON, 4);
    public static final MtsParticleLayout REGULAR_OCTAGON = MtsParticleLayout.edges(MtsParticlePatterns.OCTAGON, 4);

    public static void spawnParticle(ParticleSpawnContext context, MtsParticleLayout layout, double size) {
        Objects.requireNonNull(context, "'context' cannot be null!");
        Objects.requireNonNull(layout, "'layout' cannot be null!");
        if (!context.canSpawn()) return;
        switch (layout.mode()) {
            case EDGES -> spawnEdges(context, layout.pattern(), size, layout.density());
            case VERTICES -> spawnVertices(context, layout.pattern(), size);
            case CONCENTRIC_EDGES -> spawnConcentric(context, layout, size, true);
            case CONCENTRIC_VERTICES -> spawnConcentric(context, layout, size, false);
        }
    }

    private static void spawnConcentric(ParticleSpawnContext context, MtsParticleLayout layout, double size, boolean continuous) {
        double minimumScale = layout.minimumScale();
        double scaleStep = layout.scaleStep();
        int iteration = 0;
        while (context.canSpawn()) {
            double scale = minimumScale + iteration * scaleStep;
            if (scale > 1.0 + 1.0E-9) break;
            double actualScale = Math.min(scale, 1.0);
            double currentSize = size * actualScale;
            if (continuous) {
                spawnEdges(context, layout.pattern(), currentSize, layout.density());
            } else {
                spawnVertices(context, layout.pattern(), currentSize);
            }
            iteration++;
        }
    }

    public static void spawnEdges(ParticleSpawnContext context, ParticlePattern pattern, double size, int density) {
        if (density <= 0) return;
        int vertexCount = pattern.vertexCount();
        double denominator = density + 1.0;
        for (int side = 0; side < vertexCount; side++) {
            if (!context.canSpawn()) return;
            ParticleVertex first = pattern.vertex(side);
            ParticleVertex second = pattern.nextVertex(side);
            for (int point = 0; point <= density; point++) {
                if (!context.canSpawn()) return;
                double progress = point / denominator;
                ParticleVertex interpolated = first.interpolate(second, progress);
                context.spawn(interpolated.x() * size, 0.0, interpolated.z() * size);
            }
        }
    }

    public static void spawnVertices(ParticleSpawnContext context, ParticlePattern pattern, double size) {
        for (ParticleVertex vertex : pattern.vertices()) {
            if (!context.canSpawn()) return;
            context.spawn(vertex.x() * size, 0.0, vertex.z() * size);
        }
    }

    private ParticleLayouts() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
