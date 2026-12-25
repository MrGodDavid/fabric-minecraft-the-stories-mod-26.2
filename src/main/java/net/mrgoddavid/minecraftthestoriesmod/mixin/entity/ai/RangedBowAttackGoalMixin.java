package net.mrgoddavid.minecraftthestoriesmod.mixin.entity.ai;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.ai.goal.RangedBowAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.BowItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * @author Mr. GodDavid
 * @since 12/24/2026
 */
@Mixin(RangedBowAttackGoal.class)
public class RangedBowAttackGoalMixin {

    @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/Monster;startUsingItem(Lnet/minecraft/world/InteractionHand;)V"))
    private void mts$modifyStartUsingBow(Monster instance, InteractionHand interactionHand) {
        BowItem holdingBow = (BowItem) instance.getMainHandItem().getItem();
        instance.startUsingItem(ProjectileUtil.getWeaponHoldingHand(instance, holdingBow));
    }
}
