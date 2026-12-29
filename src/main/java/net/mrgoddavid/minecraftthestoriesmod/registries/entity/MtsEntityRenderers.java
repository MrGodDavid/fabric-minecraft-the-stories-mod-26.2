package net.mrgoddavid.minecraftthestoriesmod.registries.entity;

import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.WitherSkeletonRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.BrownBearEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.TargetDummyEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.AcacianiaEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.BirchiaEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.CherriniaEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.DenseOakieEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.JunmiEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.LightOakieEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.MangrolinoEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.OakieEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.OakieHealingBallEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.SpruciaEntityRenderer;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 9/7/2026
 */
public final class MtsEntityRenderers {

    public static void register() {
        MtsLogger.info("Entity Renderers");

        EntityRenderers.register(MtsEntityTypes.BROWN_BEAR, BrownBearEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.TARGET_DUMMY, TargetDummyEntityRenderer::new);

        EntityRenderers.register(MtsEntityTypes.ACACIANIA, AcacianiaEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.BIRCHIA, BirchiaEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.CHERRINIA, CherriniaEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.DENSE_OAKIE, DenseOakieEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.JUNMI, JunmiEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.MANGROLINO, MangrolinoEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.OAKIE, OakieEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.OAKIE_HEALING_BALL, OakieHealingBallEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.LIGHT_OAKIE, LightOakieEntityRenderer::new);
        EntityRenderers.register(MtsEntityTypes.SPRUCIA, SpruciaEntityRenderer::new);

        EntityRenderers.register(MtsEntityTypes.WITHER_SKELETON_ARCHER, WitherSkeletonRenderer::new);

        EntityRenderers.register(MtsEntityTypes.ANCIENT_OAK_BOAT, context -> new BoatRenderer(context, MtsEntityModelLayers.ANCIENT_OAK_BOAT));
        EntityRenderers.register(MtsEntityTypes.ANCIENT_OAK_CHEST_BOAT, context -> new BoatRenderer(context, MtsEntityModelLayers.ANCIENT_OAK_CHEST_BOAT));
    }

    private MtsEntityRenderers() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
