package net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry;

/**
 * A simple particle vertex with x coordinate and z coordinate.
 *
 * @author Mr. GodDavid
 * @since 12/15/2026
 */
public record ParticleVertex(double x, double z) {

    public ParticleVertex scalePos(double scale) {
        return new ParticleVertex(x * scale, z * scale);
    }

    public ParticleVertex interpolate(ParticleVertex second, double progress) {
        return new ParticleVertex(
                x + (second.x - x) * progress,
                z + (second.z - z) * progress
        );
    }

    public ParticleVertex translate(double x, double z) {
        return new ParticleVertex(this.x + x, this.z + z);
    }
}
