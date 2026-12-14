package net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.content;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.mrgoddavid.minecraftthestoriesmod.event.content.thirst.ThirstHolder;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.ThirstManager;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffect;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 12/6/2026
 */
public class ThirstyEffect extends MtsMobEffect {

    public ThirstyEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean defineBehaviorInThisTick(@NonNull ServerLevel serverLevel, @NonNull LivingEntity mob, int amplification) {
        if (mob instanceof Player player) {
            ThirstManager thirstManager = ((ThirstHolder) player).mts$getThirstManager();
            if (thirstManager != null) {
                if (thirstManager.addExhaustion(0.01F * (amplification + 1))) {
                    return true;
                }
            }
        }
        return true;
    }
}
