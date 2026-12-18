package net.mrgoddavid.minecraftthestoriesmod.client.particle.layout;

import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.ParticlePattern;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;

import java.util.Objects;

/**
 * @author Mr. GodDavid
 * @since 12/15/2026
 */
public record MtsParticleLayout(
        ParticlePattern pattern,
        ParticleSpawnMode mode,
        int density,
        double minimumScale,
        double scaleStep
) {

    public MtsParticleLayout {
        Objects.requireNonNull(pattern, "pattern cannot be null!");
        Objects.requireNonNull(mode, "mode cannot be null!");
        if (density < 0) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "'density' cannot be negative!");
        }
        if (!(minimumScale >= 0.0D && minimumScale <= 1.0D)) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "'minimumScale' must be between 0.0 and 1.0!");
        }
        if (scaleStep <= 0.0D) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "'scaleStep' must be positive!");
        }
        if ((mode == ParticleSpawnMode.EDGES || mode == ParticleSpawnMode.CONCENTRIC_EDGES) && density <= 0) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "Edge 'density' must be positive!");
        }
        if ((mode == ParticleSpawnMode.CONCENTRIC_VERTICES || mode == ParticleSpawnMode.CONCENTRIC_EDGES) && minimumScale >= 1.0D) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "Concentric 'minimumScale' must be less than 1.0!");
        }
    }

    public static MtsParticleLayout vertices(ParticlePattern pattern) {
        return new MtsParticleLayout(pattern, ParticleSpawnMode.VERTICES, 0, 0.0, 0.1);
    }

    public static MtsParticleLayout edges(ParticlePattern pattern, int density) {
        return new MtsParticleLayout(pattern, ParticleSpawnMode.EDGES, density, 0.0, 0.1);
    }

    public static MtsParticleLayout concentricVertices(ParticlePattern pattern, double minimumScale, double scaleStep) {
        return new MtsParticleLayout(pattern, ParticleSpawnMode.CONCENTRIC_VERTICES, 0, minimumScale, scaleStep);
    }

    public static MtsParticleLayout concentricEdges(ParticlePattern pattern, int density, double minimumScale, double scaleStep) {
        return new MtsParticleLayout(pattern, ParticleSpawnMode.CONCENTRIC_EDGES, density, minimumScale, scaleStep);
    }
}
