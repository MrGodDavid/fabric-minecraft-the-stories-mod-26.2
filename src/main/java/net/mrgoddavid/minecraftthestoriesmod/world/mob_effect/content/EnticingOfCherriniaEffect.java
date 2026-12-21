package net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.content;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.client.EntityUtils;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffect;

import java.util.function.Predicate;

public class EnticingOfCherriniaEffect extends MtsMobEffect {

    public EnticingOfCherriniaEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    protected boolean defineBehaviorInThisTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        if (mob instanceof Enemy) {
            this.doEnticeEnemies(serverLevel, mob, amplification);
        } else if (mob instanceof Player player) {
            this.doEnticePlayers(serverLevel, player, amplification);
        }
        return true;
    }

    private void doEnticeEnemies(ServerLevel serverLevel, LivingEntity livingEntity, int amplification) {
        if (livingEntity instanceof Mob mob) {
            float range = 16.0f + (amplification * 4.0f);
            EntityUtils.getNearestLivingEntity(
                    serverLevel,
                    mob,
                    LivingEntity.class,
                    this.doSelectValidAttackableEnemy(mob),
                    range).ifPresent(mob::setTarget);
        }
    }

    private Predicate<LivingEntity> doSelectValidAttackableEnemy(LivingEntity mob) {
        return candidate -> candidate != mob
                && candidate.isAlive()
                && candidate instanceof Enemy
                && mob.canAttack(candidate)
                && !mob.isAlliedTo(candidate);
    }

    private void doEnticePlayers(ServerLevel serverLevel, Player player, int amplification) {
        // todo
    }
}
