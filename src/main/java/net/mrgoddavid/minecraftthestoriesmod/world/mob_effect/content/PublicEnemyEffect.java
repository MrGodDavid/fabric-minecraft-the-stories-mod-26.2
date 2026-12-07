package net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.content;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/**
 * @author Mr. GodDavid
 * @since 10/9/2026
 */
public class PublicEnemyEffect extends MobEffect {

    public PublicEnemyEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        mob.setSpeed(mob.getSpeed() * 1.25f);
        return super.applyEffectTick(serverLevel, mob, amplification);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }
}
