package net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry;

import net.minecraft.util.Mth;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Mr. GodDavid
 * @since 12/15/2026
 */
public final class MtsParticlePatterns {

    public static final ParticlePattern EQUILIBRIUM_TRIANGLE = createRegularPolygon(3);
    public static final ParticlePattern SQUARE = createRegularPolygon(4);
    public static final ParticlePattern PENTAGON = createRegularPolygon(5);
    public static final ParticlePattern HEXAGON = createRegularPolygon(6);
    public static final ParticlePattern HEPTAGON = createRegularPolygon(7);
    public static final ParticlePattern OCTAGON = createRegularPolygon(8);

    public static ParticlePattern createRegularPolygon(int sides) {
        if (sides < 3) {
            ErrorMessageBuilder.infoAndThrow(ParticlePattern.class, "num of sides cannot be less than 3!");
        }
        List<ParticleVertex> vertices = new ArrayList<>(sides);
        for (int i = 0; i < sides; i++) {
            double angle = (Mth.TWO_PI * i / sides) - Mth.HALF_PI;
            vertices.add(new ParticleVertex(Math.cos(angle), Math.sin(angle)));
        }
        return new ParticlePattern(vertices);
    }

    public static ParticlePattern custom(ParticleVertex... vertices) {
        return new ParticlePattern(List.of(vertices));
    }

    public static void register() {
        MtsLogger.info("Custom Particle Spawning Patterns");
    }

    private MtsParticlePatterns() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
