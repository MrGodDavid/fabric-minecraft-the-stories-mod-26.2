package net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.content;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.mrgoddavid.minecraftthestoriesmod.event.content.thirst.ThirstHolder;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.HydrationData;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffect;

/**
 * @author Mr. GodDavid
 * @since 12/20/2026
 */
public class HydrationEffect extends MtsMobEffect {

    public HydrationEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    protected boolean defineBehaviorInThisTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        if (mob instanceof Player player) {
            HydrationData hydrationData = ((ThirstHolder) player).mts$getThirstManager();
            if (hydrationData != null) {
                int drinkingHydrationPoint = amplification + 1;
                float reducingExhaustion = -0.001F * (amplification + 1);
                if (hydrationData.drink(drinkingHydrationPoint, reducingExhaustion)) {
                    return true;
                }
            }
        }
        return true;
    }
}
