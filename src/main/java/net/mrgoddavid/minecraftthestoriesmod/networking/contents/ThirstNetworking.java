package net.mrgoddavid.minecraftthestoriesmod.networking.contents;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.mrgoddavid.minecraftthestoriesmod.networking.payload.s2c.ThirstPayloadS2C;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.HydrationData;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 9/17/2026
 */
public class ThirstNetworking {

    private ThirstNetworking() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    public static void sync(ServerPlayer player, HydrationData hydrationData) {
        ServerPlayNetworking.send(player, new ThirstPayloadS2C(hydrationData.getHydrationPoint()));
    }
}
