package net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry;

import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;

import java.util.List;
import java.util.Objects;

/**
 * Stores a list of {@link ParticleVertex}.
 *
 * @author Mr. GodDavid
 * @since 12/15/2026
 */
public record ParticlePattern(List<ParticleVertex> vertices) {

    public ParticlePattern {
        Objects.requireNonNull(vertices, "vertices cannot be null");
        if (vertices.size() < 3) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "Vertices cannot have size of less than 3!");
        }
        if (vertices.stream().anyMatch(Objects::isNull)) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), "Vertices list contain null element(s)!");
        }
    }

    public int vertexCount() {
        return this.vertices.size();
    }

    public ParticleVertex vertex(int index) {
        return this.vertices.get(index);
    }

    public ParticleVertex nextVertex(int index) {
        int maxSize = this.vertexCount();
        return this.vertices.get((index + 1) % maxSize);
    }

    public ParticlePattern scale(double scale) {
        return new ParticlePattern(this.vertices.stream().map(vertex -> vertex.scalePos(scale)).toList());
    }

    public ParticlePattern translate(double x, double z) {
        return new ParticlePattern(this.vertices.stream().map(vertex -> vertex.translate(x, z)).toList());
    }
}
