package net.mrgoddavid.minecraftthestoriesmod.entity.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.model.MangrolinoEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.MangrolinoEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/15/2026
 */
@SuppressWarnings({"SpellCheckingInspection"})
public class MangrolinoEntityRenderer extends AbstractWoodlinEntityRenderer<MangrolinoEntity, MangrolinoEntityRenderState, MangrolinoEntityModel> {

    public MangrolinoEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new MangrolinoEntityModel(context.bakeLayer(MtsEntityModelLayers.MANGROLINO)), 0.2f);
    }

    @Override
    protected SimpleParticleType getWoodlinNormalParticleType() {
        return MtsParticleTypes.YELLOW_CLOUD_PARTICLE;
    }

    @Override
    protected SimpleParticleType getWoodlinWarningParticleType() {
        return MtsParticleTypes.ORANGE_CLOUD_PARTICLE;
    }

    @Override
    protected SimpleParticleType getWoodlinAttackingParticleType() {
        return MtsParticleTypes.RED_CLOUD_PARTICLE;
    }

    @Override
    protected void spawnEffectBorderParticles(MangrolinoEntityRenderState renderState) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.square(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(renderState),
                renderState.entityUUID,
                "mangrolino_border_particles",
                WOODLIN_BORDER_PARTICLE_TIMER,
                renderState,
                0.0D,
                MangrolinoEntity.SWIMMER_AND_WATER_BREATHING_RADIUS,
                false,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(MangrolinoEntityRenderState renderState) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillSquare(
                mc,
                RANDOM_PULSE,
                MtsParticleTypes.MANGROLINO_SWIMMER_BOOST_PARTICLE,
                renderState.entityUUID,
                "mangrolino_swimmer_and_hydration_filling_particles",
                WOODLIN_FILLING_PARTICLES_TIMER,
                renderState,
                0.0D,
                MangrolinoEntity.SWIMMER_AND_WATER_BREATHING_RADIUS,
                MAX_FILLING_PARTICLES_COUNT,
                ParticleSpawnContext.RandomnessMode.NONE,
                false
        );
    }

    @Override
    protected int getEyeGlowColor() {
        return 0xFFFFFFFF;
    }

    @Override
    public @NonNull Identifier getTextureLocation(MangrolinoEntityRenderState state) {
        return MtsEntityTextures.MANGROLINO;
    }

    @Override
    public MangrolinoEntityRenderState createRenderState() {
        return new MangrolinoEntityRenderState();
    }

    @Override
    public void extractRenderState(MangrolinoEntity entity, MangrolinoEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.abilityUseAnimationState.copyFrom(entity.aquaBuffAnimationState);
        state.swimAnimationState.copyFrom(entity.swimAnimationState);
    }
}
