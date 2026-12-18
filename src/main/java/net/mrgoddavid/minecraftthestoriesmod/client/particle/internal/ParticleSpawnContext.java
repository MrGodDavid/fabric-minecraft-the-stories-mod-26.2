package net.mrgoddavid.minecraftthestoriesmod.client.particle.internal;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.RandomSource;
import net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.RandomPulse;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;

/**
 * @author Mr. GodDavid
 * @since 12/15/2026
 */
public class ParticleSpawnContext {

    private static final float RANDOMNESS = 0.5f;

    public enum RandomnessMode {
        NONE,
        PER_PATTERN,
        PER_PARTICLE;
    }

    private final Minecraft mc;
    private final ParticleOptions particleType;
    private final LivingEntityRenderState renderState;
    private final RandomPulse randomPulse;
    private final RandomnessMode randomnessMode;
    private final double yOffset;
    private double sharedRandomX;
    private double sharedRandomY;
    private double sharedRandomZ;
    private boolean sharedRandomInitialized;

    public ParticleSpawnContext(
            final Minecraft minecraft,
            final ParticleOptions particleType,
            final LivingEntityRenderState renderState,
            final RandomPulse randomPulse,
            final double yOffset,
            final RandomnessMode randomnessMode
    ) {
        this.mc = minecraft;
        this.particleType = particleType;
        this.renderState = renderState;
        this.randomPulse = randomPulse;
        this.randomnessMode = randomnessMode;
        this.yOffset = yOffset;
    }

    public boolean isLocked() {
        return this.randomPulse.isLock();
    }

    public boolean canSpawn() {
        return this.mc.level != null && !this.isLocked();
    }

    public void spawn(double localX, double localY, double localZ) {
        if (!this.canSpawn()) return;

        double randomX = 0.0D;
        double randomY = 0.0D;
        double randomZ = 0.0D;
        if (this.randomnessMode == RandomnessMode.PER_PARTICLE) {
            RandomSource random = this.mc.level.getRandom();
            randomX = MathUtils.randomOffset(random, RANDOMNESS);
            randomY = MathUtils.randomOffset(random, RANDOMNESS);
            randomZ = MathUtils.randomOffset(random, RANDOMNESS);

        } else if (this.randomnessMode == RandomnessMode.PER_PATTERN) {
            this.initializeSharedRandomness();
            randomX = sharedRandomX;
            randomY = sharedRandomY;
            randomZ = sharedRandomZ;
        }

        this.mc.level.addParticle(
                particleType,
                this.renderState.x + localX + randomX,
                this.renderState.y + this.yOffset + localY + randomY,
                this.renderState.z + localZ + randomZ,
                0.0D,
                0.0D,
                0.0D
        );
    }

    private void initializeSharedRandomness() {
        if (sharedRandomInitialized) return;
        if (this.mc == null) return;
        RandomSource random = this.mc.level.getRandom();
        this.sharedRandomX = MathUtils.randomOffset(random, RANDOMNESS);
        this.sharedRandomY = MathUtils.randomOffset(random, RANDOMNESS);
        this.sharedRandomZ = MathUtils.randomOffset(random, RANDOMNESS);
        this.sharedRandomInitialized = true;
    }
}
