package net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.content;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffect;

/**
 * @author Mr. GodDavid
 * @since 12/10/2026
 */
public class CrawlingOfBirchia extends MtsMobEffect {

    public CrawlingOfBirchia(MobEffectCategory category, int color) {
        super(category, color);
        this.addAttributeModifier(
                Attributes.JUMP_STRENGTH,
                Constants.modId("bypass_jump_boost"),
                -1.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
    }

    @Override
    protected boolean defineBehaviorInThisTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        if (mob.hasEffect(MobEffects.JUMP_BOOST)) {
            mob.removeEffect(MobEffects.JUMP_BOOST);
        }

        return true;
    }
}
