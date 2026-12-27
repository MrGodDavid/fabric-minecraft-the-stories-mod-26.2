package net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.level.Level;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.client.LevelUtils;

/**
 * An interface for any bow that shoots tipped arrows.
 *
 * @author Mr. GodDavid
 * @since 12/23/2026
 */
public interface MtsTippedBow {

    Holder<MobEffect> getArrowMobEffect();

    default AbstractArrow setArrowMobEffect(Level level, AbstractArrow abstractArrow) {
        return this.setArrowMobEffect(level, abstractArrow, 120);
    }

    default AbstractArrow setArrowMobEffect(Level level, AbstractArrow abstractArrow, int baseTick) {
        if (abstractArrow instanceof Arrow arrow) {
            int difficultyModifier = LevelUtils.difficultyToModifier(level) + 1;
            int duration = (baseTick * difficultyModifier) / 2 + 100;
            arrow.addEffect(new MobEffectInstance(this.getArrowMobEffect(), duration));
        }
        return abstractArrow;
    }
}
