package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.dense_oakie;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.ParticleSpawnRules;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.birchia.BirchiaEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.cherrinia.CherriniaEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.cherrinia.CherriniaEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.cherrinia.CherriniaEntityRenderState;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Timer;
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
        MtsParticleSpawner.equilibriumTriangle(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(state),
                state.entityUUID,
                "dense_oakie_border_particles",
                new Timer(40),
                state,
                0.0,
                DenseOakieEntity.STRENGTH_RADIUS,
                3,
                ParticleSpawnRules.EQUILIBRIUM_SPAWN_RULES.EQUILIBRIUM_TRIANGLE_CONTINUOUS,
                false,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(DenseOakieEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillEquilibriumTriangle(
                mc,
                RANDOM_PULSE,
                MtsParticleTypes.DENSE_OAKIE_STRENGTH_PARTICLE,
                state.entityUUID,
                "dense_oakie_stregnth_effect_particle",
                new Timer(40),
                state,
                0.0,
                DenseOakieEntity.STRENGTH_RADIUS,
                3,
                ParticleSpawnRules.EQUILIBRIUM_TRIANGLE_FILL_RULES.FILL_EQUILIBRIUM_TRIANGLE_CONTINUOUS,
                false,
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
