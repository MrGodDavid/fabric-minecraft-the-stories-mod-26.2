package net.mrgoddavid.minecraftthestoriesmod.registries.client;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.mrgoddavid.minecraftthestoriesmod.block.content.ore_compressor.OreCompressorFreewheelModel;
import net.mrgoddavid.minecraftthestoriesmod.block.content.woodlin_pot.WoodlinPotBranchModel;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 12/19/2026
 */
public final class MtsModelLayerRegistries {

    public static void register() {
        MtsLogger.info("Custom Model Layers");

        ModelLayerRegistry.registerModelLayer(MtsEntityModelLayers.ORE_COMPRESSOR, OreCompressorFreewheelModel::getTexturedModelData);
        ModelLayerRegistry.registerModelLayer(MtsEntityModelLayers.WOODLIN_POT, WoodlinPotBranchModel::createTexturedModelData);
    }

    private MtsModelLayerRegistries() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
