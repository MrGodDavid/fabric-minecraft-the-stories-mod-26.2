package net.mrgoddavid.minecraftthestoriesmod.registries.client;

import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.mrgoddavid.minecraftthestoriesmod.block.content.ender_exalter.EnderExalterBlockRenderer;
import net.mrgoddavid.minecraftthestoriesmod.block.content.ore_compressor.OreCompressorBlockRenderer;
import net.mrgoddavid.minecraftthestoriesmod.block.content.woodlin_pot.WoodlinPotBlockRenderer;
import net.mrgoddavid.minecraftthestoriesmod.registries.MtsBlockEntities;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 12/19/2026
 */
public final class MtsBlockEntityRendererRegistries {

    public static void register() {
        MtsLogger.info("Custom Block Entity Renderers");

        BlockEntityRenderers.register(MtsBlockEntities.ORE_COMPRESSOR_BE, OreCompressorBlockRenderer::new);
        BlockEntityRenderers.register(MtsBlockEntities.WOODLIN_POT_BE, WoodlinPotBlockRenderer::new);
        BlockEntityRenderers.register(MtsBlockEntities.ENDER_EXALTER_BE, EnderExalterBlockRenderer::new);
    }

    private MtsBlockEntityRendererRegistries() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
