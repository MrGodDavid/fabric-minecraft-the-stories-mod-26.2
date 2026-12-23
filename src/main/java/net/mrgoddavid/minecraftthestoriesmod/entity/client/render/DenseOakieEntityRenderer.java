package net.mrgoddavid.minecraftthestoriesmod.entity.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.model.DenseOakieEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.DenseOakieEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/15/2026
 */
@SuppressWarnings({"SpellCheckingInspection"})
public class DenseOakieEntityRenderer extends AbstractWoodlinEntityRenderer<DenseOakieEntity, DenseOakieEntityRenderState, DenseOakieEntityModel> {

    public DenseOakieEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new DenseOakieEntityModel(context.bakeLayer(MtsEntityModelLayers.DENSE_OAKIE)), 0.2f);
    }

    @Override
    protected SimpleParticleType getWoodlinNormalParticleType() {
        return MtsParticleTypes.GREEN_CLOUD_PARTICLE;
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
    protected void spawnEffectBorderParticles(DenseOakieEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.regularOctagon(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(state),
                state.entityUUID,
                "dense_oakie_border_particles",
                WOODLIN_BORDER_PARTICLE_TIMER,
                state,
                0.0,
                DenseOakieEntity.STRENGTH_RADIUS,
                false,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(DenseOakieEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillOctagon(
                mc,
                RANDOM_PULSE,
                MtsParticleTypes.DENSE_OAKIE_STRENGTH_PARTICLE,
                state.entityUUID,
                "dense_oakie_strength_effect_particle",
                WOODLIN_FILLING_PARTICLES_TIMER,
                state,
                0.0,
                DenseOakieEntity.STRENGTH_RADIUS,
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
    public @NonNull Identifier getTextureLocation(DenseOakieEntityRenderState state) {
        return MtsEntityTextures.DENSE_OAKIE;
    }

    @Override
    public DenseOakieEntityRenderState createRenderState() {
        return new DenseOakieEntityRenderState();
    }
}
