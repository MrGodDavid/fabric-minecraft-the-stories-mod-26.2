package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.light_oakie;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.ParticleSpawnRules;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.junmi.JunmiEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.junmi.JunmiEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.junmi.JunmiEntityRenderState;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.oakie.OakieEntity;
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
    protected void spawnEffectBorderParticles(LightOakieEntityRenderState renderState) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.circle(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(renderState),
                renderState.entityUUID,
                "light_oakie_particle_circle",
                new Timer(60),
                renderState,
                0.5,
                LightOakieEntity.INVISIBLE_RADIUS,
                ParticleSpawnRules.CIRCLE_SPAWN_RULES.CIRCLE_SIXTEEN_DIR,
                true,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(LightOakieEntityRenderState renderState) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillCircle(
                mc,
                RANDOM_PULSE,
                MtsParticleTypes.OAKIE_REGENERATION_PARTICLE,
                renderState.entityUUID,
                "light_oakie_invisible_particle",
                new Timer(40),
                renderState,
                0.0,
                LightOakieEntity.INVISIBLE_RADIUS,
                2,
                ParticleSpawnRules.CIRCLE_FILL_RULES.FILL_CIRCLE_EIGHT_DIR,
                true,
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
