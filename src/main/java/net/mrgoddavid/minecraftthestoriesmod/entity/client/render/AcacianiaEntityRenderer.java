package net.mrgoddavid.minecraftthestoriesmod.entity.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.layout.ParticleSpawnMode;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.AcacianiaEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.model.AcacianiaEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/7/2026
 */
@SuppressWarnings({"SpellCheckingInspection"})
public class AcacianiaEntityRenderer extends AbstractWoodlinEntityRenderer<AcacianiaEntity, AcacianiaEntityRenderState, AcacianiaEntityModel> {

    public AcacianiaEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new AcacianiaEntityModel(context.bakeLayer(MtsEntityModelLayers.ACACIANIA)), 0.2f);
    }

    @Override
    public void extractRenderState(AcacianiaEntity entity, AcacianiaEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.abilityUseAnimationState.copyFrom(entity.hydrateAnimationState);
    }

    @Override
    protected SimpleParticleType getWoodlinNormalParticleType() {
        return MtsParticleTypes.BLUE_CLOUD_PARTICLE;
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
    protected void spawnEffectBorderParticles(AcacianiaEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.circle(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(state),
                state.entityUUID,
                "acaciania_border_particles",
                WOODLIN_BORDER_PARTICLE_TIMER,
                state,
                0.0D,
                AcacianiaEntity.SPEED_BOOST_RADIUS,
                16,
                ParticleSpawnMode.EDGES,
                1,
                ParticleSpawnContext.RandomnessMode.NONE,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(AcacianiaEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillCircle(
                mc,
                RANDOM_PULSE,
                MtsParticleTypes.ACACIANIA_SWIFTNESS_PARTICLE,
                state.entityUUID,
                "acaciania_swiftness_particles_fill_circle",
                WOODLIN_FILLING_PARTICLES_TIMER,
                state,
                0.0D,
                AcacianiaEntity.SPEED_BOOST_RADIUS,
                MAX_FILLING_PARTICLES_COUNT,
                ParticleSpawnContext.RandomnessMode.NONE,
                false
        );
    }

    @Override
    protected int getEyeGlowColor() {
        return 0;
    }

    @Override
    public @NonNull Identifier getTextureLocation(AcacianiaEntityRenderState state) {
        return MtsEntityTextures.ACACIANIA;
    }

    @Override
    public AcacianiaEntityRenderState createRenderState() {
        return new AcacianiaEntityRenderState();
    }
}
