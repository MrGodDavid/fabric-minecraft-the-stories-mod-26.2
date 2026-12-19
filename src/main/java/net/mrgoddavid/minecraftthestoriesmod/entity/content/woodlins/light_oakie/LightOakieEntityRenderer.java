package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.light_oakie;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.layout.ParticleSpawnMode;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Timer;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/15/2026
 */
@SuppressWarnings({"SpellCheckingInspection"})
public class LightOakieEntityRenderer extends AbstractWoodlinEntityRenderer<LightOakieEntity, LightOakieEntityRenderState, LightOakieEntityModel> {

    public LightOakieEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new LightOakieEntityModel(context.bakeLayer(MtsEntityModelLayers.LIGHT_OAKIE)), 0.2f);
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
    protected void spawnEffectBorderParticles(LightOakieEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.circle(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(state),
                state.entityUUID,
                "light_oakie_border_particles",
                WOODLIN_BORDER_PARTICLE_TIMER,
                state,
                0.0D,
                LightOakieEntity.INVISIBLE_RADIUS,
                16,
                ParticleSpawnMode.EDGES,
                1,
                ParticleSpawnContext.RandomnessMode.NONE,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(LightOakieEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillCircle(
                mc,
                RANDOM_PULSE,
                MtsParticleTypes.OAKIE_REGENERATION_PARTICLE,
                state.entityUUID,
                "light_oakie_invisible_particles_fill_circle",
                WOODLIN_FILLING_PARTICLES_TIMER,
                state,
                0.0D,
                LightOakieEntity.INVISIBLE_RADIUS,
                MAX_FILLING_PARTICLES_COOUNT,
                ParticleSpawnContext.RandomnessMode.NONE,
                false
        );
    }

    @Override
    protected int getEyeGlowColor() {
        return 0xFFFFFFFF;
    }

    @Override
    public @NonNull Identifier getTextureLocation(LightOakieEntityRenderState state) {
        return MtsEntityTextures.LIGHT_OAKIE;
    }

    @Override
    public LightOakieEntityRenderState createRenderState() {
        return new LightOakieEntityRenderState();
    }
}
