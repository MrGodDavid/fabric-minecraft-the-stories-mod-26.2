package net.mrgoddavid.minecraftthestoriesmod.registries;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.TargetDummyDamageManager;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.ThirstClientManager;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;

/**
 * @author Mr. GodDavid
 * @since 10/9/2026
 */
public final class MtsClientTickEventRegistries {

    public static void register() {
        MtsLogger.info("Custom End Client Tick Events");

        ClientTickEvents.END_CLIENT_TICK.register((client) -> {
            TargetDummyDamageManager.tick();

            if (client.player == null) {
                ThirstClientManager.reset();
                return;
            }
            ThirstClientManager.tick(client.player);
        });
    }

    private MtsClientTickEventRegistries() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
