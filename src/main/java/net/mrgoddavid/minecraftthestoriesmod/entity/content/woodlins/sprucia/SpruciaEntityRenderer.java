package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.sprucia;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.internal.ParticleSpawnContext;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.AbstractWoodlinEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.mangrolino.MangrolinoEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.mangrolino.MangrolinoEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.mangrolino.MangrolinoEntityRenderState;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/15/2026
 */
@SuppressWarnings({"SpellCheckingInspection"})
public class SpruciaEntityRenderer extends AbstractWoodlinEntityRenderer<SpruciaEntity, SpruciaEntityRenderState, SpruciaEntityModel> {

    public SpruciaEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new SpruciaEntityModel(context.bakeLayer(MtsEntityModelLayers.SPRUCIA)), 0.2f);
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
    protected void spawnEffectBorderParticles(SpruciaEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.regularHexagon(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(state),
                state.entityUUID,
                "sprucia_border_particle",
                WOODLIN_BORDER_PARTICLE_TIMER,
                state,
                0.0D,
                SpruciaEntity.INCREASING_ATTACK_SPEED_RADIUS,
                false,
                false
        );
    }

    @Override
    protected void spawnTamedWoodlinAbilityUseParticles(SpruciaEntityRenderState state) {
        Minecraft mc = Minecraft.getInstance();
        MtsParticleSpawner.fillHexagon(
                mc,
                RANDOM_PULSE,
                super.getWoodlinBorderParticleTypes(state),
                state.entityUUID,
                "sprucia_border_particle",
                WOODLIN_BORDER_PARTICLE_TIMER,
                state,
                0.0D,
                SpruciaEntity.INCREASING_ATTACK_SPEED_RADIUS,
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
    public @NonNull Identifier getTextureLocation(SpruciaEntityRenderState state) {
        return MtsEntityTextures.SPRUCIA;
    }

    @Override
    public SpruciaEntityRenderState createRenderState() {
        return new SpruciaEntityRenderState();
    }
}
