package net.mrgoddavid.minecraftthestoriesmod.world.mob_effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 12/11/2026
 */
public abstract class MtsMobEffect extends MobEffect {

    protected MtsMobEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }

    @Override
    public boolean applyEffectTick(@NonNull ServerLevel serverLevel, @NonNull LivingEntity mob, int amplification) {
        return this.defineBehaviorInThisTick(serverLevel, mob, amplification);
    }

    protected abstract boolean defineBehaviorInThisTick(ServerLevel serverLevel, LivingEntity mob, int amplification);
}
