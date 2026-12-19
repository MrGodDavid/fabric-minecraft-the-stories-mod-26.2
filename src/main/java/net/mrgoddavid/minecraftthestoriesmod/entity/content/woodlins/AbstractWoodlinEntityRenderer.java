package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.particles.SimpleParticleType;
import net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.RandomPulse;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Timer;

/**
 * @author Mr. GodDavid
 * @since 11/5/2026
 */
@SuppressWarnings({"NullableProblems"})
public abstract class AbstractWoodlinEntityRenderer<T extends AbstractWoodlinEntity, S extends AbstractWoodlinEntityRenderState, M extends EntityModel<S>> extends MobRenderer<T, S, M> {

    protected static final RandomPulse RANDOM_PULSE = RandomPulse.builder(100).origin(0).probability(50).build();
    protected static final Timer WOODLIN_BORDER_PARTICLE_TIMER = new Timer(40);
    protected static final Timer WOODLIN_FILLING_PARTICLES_TIMER = new Timer(40);
    protected static final int MAX_FILLING_PARTICLES_COOUNT = 20;


    public AbstractWoodlinEntityRenderer(EntityRendererProvider.Context context, M model, float shadow) {
        super(context, model, shadow);
    }

    @Override
    public void extractRenderState(T entity, S state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.tameAnimationState.copyFrom(entity.tameAnimationState);
        state.enchantingAnimationState.copyFrom(entity.enchantingAnimationState);
        state.disenchantingAnimationState.copyFrom(entity.disenchantingAnimationState);
        state.enchanting = entity.isEnchanting();
        state.entityUUID = entity.getUUID();
        state.eyeColor = this.selectEyeColor(entity);
        state.isAttacking = entity.isDefending();
        state.isWarning = entity.isWarning();
    }

    @Override
    public void submit(S state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        super.submit(state, poseStack, submitNodeCollector, camera);
        RANDOM_PULSE.tick();

        this.spawnEffectBorderParticles(state);
        if (state.enchanting) {
            this.spawnTamedWoodlinAbilityUseParticles(state);
        }
    }

    protected final SimpleParticleType getWoodlinBorderParticleTypes(S woodlinRenderState) {
        if (woodlinRenderState.isAttacking) {
            return this.getWoodlinAttackingParticleType();

        } else if (woodlinRenderState.isWarning) {
            return this.getWoodlinWarningParticleType();

        } else {
            return this.getWoodlinNormalParticleType();
        }
    }

    protected abstract SimpleParticleType getWoodlinNormalParticleType();

    protected abstract SimpleParticleType getWoodlinWarningParticleType() ;

    protected abstract SimpleParticleType getWoodlinAttackingParticleType();

    protected abstract void spawnEffectBorderParticles(S state);

    protected abstract void spawnTamedWoodlinAbilityUseParticles(S state);

    protected abstract int getEyeGlowColor();

    private int selectEyeColor(T woodlin) {
        return woodlin.isEnchanting() ? this.getEyeGlowColor() : 0xFF000000;
    }
}
