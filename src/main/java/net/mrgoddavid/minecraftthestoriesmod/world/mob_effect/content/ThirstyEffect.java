package net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.content;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.mrgoddavid.minecraftthestoriesmod.event.content.thirst.ThirstHolder;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.ThirstManager;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 12/6/2026
 */
public class ThirstyEffect extends MobEffect {

    public ThirstyEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(@NonNull ServerLevel serverLevel, @NonNull LivingEntity mob, int amplification) {
        if (mob instanceof Player player) {
            ThirstManager thirstManager = ((ThirstHolder) player).mts$getThirstManager();
            if (thirstManager != null) {
                if (thirstManager.addExhaustion(0.01F * (amplification + 1))) {
                    return super.applyEffectTick(serverLevel, mob, amplification);
                }
            }
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }
}
