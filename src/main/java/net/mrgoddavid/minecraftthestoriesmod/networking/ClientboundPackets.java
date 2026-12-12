package net.mrgoddavid.minecraftthestoriesmod.networking;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.world.entity.Entity;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.DodgeRollAnimationManager;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.TargetDummyDamageManager;
import net.mrgoddavid.minecraftthestoriesmod.networking.payload.s2c.DodgeRollAnimationPayloadS2C;
import net.mrgoddavid.minecraftthestoriesmod.networking.payload.s2c.TargetDummyDamageNumberS2C;
import net.mrgoddavid.minecraftthestoriesmod.networking.payload.s2c.ThirstPayloadS2C;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.ThirstClientManager;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;

/**
 * @author Mr. GodDavid
 * @since 9/17/2026
 */
@SuppressWarnings({"SpellCheckingInspection", "resource"})
public class ClientboundPackets {

    public static void handleThirstPayload(ThirstPayloadS2C thirstPayloadS2C, ClientPlayNetworking.Context context) {
        ThirstClientManager.setThirst(thirstPayloadS2C.thirst());
        ThirstClientManager.setHasThirstyEffect(context.player().hasEffect(MtsMobEffects.THIRSTY));
    }

    public static void handleTargetDummyDamagedPayload(TargetDummyDamageNumberS2C payload, ClientPlayNetworking.Context context) {
        context.client().execute(() -> {
            if (context.client().level == null) return;
            Entity entity = context.client().level.getEntity(payload.entityId());
            if (entity == null) return;
            TargetDummyDamageManager.addDamage(entity, payload.damage());
        });
    }

    public static void handleDodgeRollAnimationPayload(DodgeRollAnimationPayloadS2C payload, ClientPlayNetworking.Context context) {
        context.client().execute(() -> {
            if (context.client().level == null) return;
            DodgeRollAnimationManager.startRoll(payload.entityId(), payload.duration());
        });
    }

    private ClientboundPackets() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
