package net.mrgoddavid.minecraftthestoriesmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.mrgoddavid.minecraftthestoriesmod.advancement_trigger.MtsAdvancementTriggers;
import net.mrgoddavid.minecraftthestoriesmod.block.content.ender_exalter.EnderExalterBlockRenderer;
import net.mrgoddavid.minecraftthestoriesmod.block.content.ore_compressor.OreCompressorBlockRenderer;
import net.mrgoddavid.minecraftthestoriesmod.block.content.ore_compressor.OreCompressorFreewheelModel;
import net.mrgoddavid.minecraftthestoriesmod.block.content.woodlin_pot.WoodlinPotBlockRenderer;
import net.mrgoddavid.minecraftthestoriesmod.block.content.woodlin_pot.WoodlinPotBranchModel;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.MtsBlockEntities;
import net.mrgoddavid.minecraftthestoriesmod.client.MtsKeyMappings;
import net.mrgoddavid.minecraftthestoriesmod.networking.payload.c2s.DodgeRollPayloadC2S;
import net.mrgoddavid.minecraftthestoriesmod.registries.*;
import net.mrgoddavid.minecraftthestoriesmod.registries.client.MtsMenuScreens;

import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.WoodlinEventRegistries;
import net.mrgoddavid.minecraftthestoriesmod.test.MtsTestWorld;
import net.mrgoddavid.minecraftthestoriesmod.gui.tooltip.MtsItemTooltips;

public class MinecraftTheStoriesModClient implements ClientModInitializer {

    /**
     * Runs the mod initializer on the client environment.
     */
    @Override
    public void onInitializeClient() {

        MtsTestWorld.changeDevTitleScreen();
        ModelLayerRegistry.registerModelLayer(MtsEntityModelLayers.ORE_COMPRESSOR, OreCompressorFreewheelModel::getTexturedModelData);
        ModelLayerRegistry.registerModelLayer(MtsEntityModelLayers.WOODLIN_POT, WoodlinPotBranchModel::createTexturedModelData);
        BlockEntityRenderers.register(MtsBlockEntities.ORE_COMPRESSOR_BE, OreCompressorBlockRenderer::new);
        BlockEntityRenderers.register(MtsBlockEntities.WOODLIN_POT_BE, WoodlinPotBlockRenderer::new);
        BlockEntityRenderers.register(MtsBlockEntities.ENDER_EXALTER_BE, EnderExalterBlockRenderer::new);
        MtsMenuScreens.registerBlockScreens();
        MtsMenuScreens.registerItemScreens();
        MtsItemTooltips.register();
        MtsFluidRenderingRegistries.register();
        MtsParticleTypeRegistries.register();

        MtsServerTickEventRegistries.register();
        MtsClientTickEventRegistries.register();
        MtsBlockColorRegistries.register();
        MtsKeyMappings.register();
        ClientTickEvents.END_CLIENT_TICK.register(MinecraftTheStoriesModClient::onEndTick);

//        ParticleProviderRegistry.register(MtsParticleTypes.COLORFUL_CLOUD_PARTICLE, sprites -> new ColorfulPlayerCloudParticle.Provider(sprites).color(100, 100, 100, 255));

//        ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipFlag, lines) -> {
//            if (stack.is(Items.DIAMOND_SWORD) || stack.is(Items.NETHERITE_SWORD)) {
//                lines.add(Component.literal("A weapon forged in ancient times").withStyle(ChatFormatting.GOLD));
//            }
//        });

        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, hitResult) -> {
            if (!(player instanceof ServerPlayer serverPlayer)) {
                return;
            }

            ItemStack tool = player.getMainHandItem();
            MtsAdvancementTriggers.MINE_BLOCK_WITH_TOOL_TRIGGER.trigger(
                    serverPlayer, state, tool
            );
        });
    }

    private static void onEndTick(Minecraft client) {
        while (MtsKeyMappings.DODGE_ROLL.consumeClick()) {
            if (client.player == null || client.level == null) continue;
            if (client.isPaused()) continue;
            ClientPlayNetworking.send(new DodgeRollPayloadC2S());
        }
    }
}
