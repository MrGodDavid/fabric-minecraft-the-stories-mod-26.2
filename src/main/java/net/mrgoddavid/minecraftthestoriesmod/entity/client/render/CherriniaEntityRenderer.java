package net.mrgoddavid.minecraftthestoriesmod.entity.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.model.CherriniaEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.CherriniaEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/15/2026
 */
@SuppressWarnings({"SpellCheckingInspection"})
public class CherriniaEntityRenderer extends AbstractWoodlinEntityRenderer<CherriniaEntity, CherriniaEntityRenderState, CherriniaEntityModel> {

    public CherriniaEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new CherriniaEntityModel(context.bakeLayer(MtsEntityModelLayers.CHERRINIA)), 0.2f);
    }

    @Override
    protected SimpleParticleType getWoodlinNormalParticleType() {
        return MtsParticleTypes.VIOLET_CLOUD_PARTICLE;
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
    protected void spawnEffectBorderParticles(CherriniaEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.regularPentagon(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(state),
                state.entityUUID,
                "cherrinia_border_particles",
               WOODLIN_BORDER_PARTICLE_TIMER,
                state,
                0.0D,
                CherriniaEntity.ENTICING_RADIUS,
                false,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(CherriniaEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillPentagon(
                mc,
                RANDOM_PULSE,
                MtsParticleTypes.CHERRINIA_ENTICEMENT_PARTICLE,
                state.entityUUID,
                "cherrinia_enticing_filling_particles",
                WOODLIN_FILLING_PARTICLES_TIMER,
                state,
                0.0D,
                CherriniaEntity.ENTICING_RADIUS,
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
    public @NonNull Identifier getTextureLocation(CherriniaEntityRenderState state) {
        return MtsEntityTextures.CHERRINIA;
    }

    @Override
    public CherriniaEntityRenderState createRenderState() {
        return new CherriniaEntityRenderState();
    }
}
