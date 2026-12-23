package net.mrgoddavid.minecraftthestoriesmod.entity.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.model.JunmiEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.JunmiEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/15/2026
 */
@SuppressWarnings({"SpellCheckingInspection"})
public class JunmiEntityRenderer extends AbstractWoodlinEntityRenderer<JunmiEntity, JunmiEntityRenderState, JunmiEntityModel> {

    public JunmiEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new JunmiEntityModel(context.bakeLayer(MtsEntityModelLayers.JUNMI)), 0.2f);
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
    protected void spawnEffectBorderParticles(JunmiEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.regularHeptagon(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(state),
                state.entityUUID,
                "jumni_border_particles",
                WOODLIN_BORDER_PARTICLE_TIMER,
                state,
                0.0D,
                JunmiEntity.JUNMI_HYDRATION_SIZE,
                false,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(JunmiEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillHeptagon(
                mc,
                RANDOM_PULSE,
                MtsParticleTypes.JUNMI_HYDRATION_PARTICLE,
                state.entityUUID,
                "junmi_hydration_filling_particles",
                WOODLIN_FILLING_PARTICLES_TIMER,
                state,
                0.0D,
                JunmiEntity.JUNMI_HYDRATION_SIZE,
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
    public @NonNull Identifier getTextureLocation(JunmiEntityRenderState state) {
        return MtsEntityTextures.JUNMI;
    }

    @Override
    public JunmiEntityRenderState createRenderState() {
        return new JunmiEntityRenderState();
    }
}
