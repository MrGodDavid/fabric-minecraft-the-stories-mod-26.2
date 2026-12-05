package net.mrgoddavid.minecraftthestoriesmod.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.item.ItemStack;
import net.mrgoddavid.minecraftthestoriesmod.client.model.effects.MtsDaffiAnimator;
import net.mrgoddavid.minecraftthestoriesmod.client.model.effects.MtsPlayerAnimationHandlers;
import net.mrgoddavid.minecraftthestoriesmod.client.model.effects.animation.MtsPlayerAnimations;
import net.mrgoddavid.minecraftthestoriesmod.client.model.effects.animation.StrongIronLongSharpKnifeSwingAnimation;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItems;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.DodgeRollAnimationManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

/**
 * @author Mr. GodDavid
 * @since 11/26/2026
 */
@Mixin(PlayerModel.class)
public class PlayerModelMixin {

    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("TAIL"))
    private void mts$addPlayerAnimations(AvatarRenderState state, CallbackInfo ci) {
        PlayerModel playerModel = (PlayerModel) (Object) this;

        float partialTick = MtsDaffiAnimator.getPartialTicks(state);
        if (DodgeRollAnimationManager.isRolling(state.id)) {
            float animationFrame = DodgeRollAnimationManager.getProgress(state.id, partialTick);
            MtsPlayerAnimations.DODGE_ROLL.animate(playerModel, animationFrame);
        }

        Optional.ofNullable(Minecraft.getInstance().player).ifPresent(localPlayer -> {
            ItemStack mainHandItemStack = localPlayer.getMainHandItem();
            if (mainHandItemStack.is(MtsItems.STRONG_IRON_BIG_MACE)) {
                if (MtsPlayerAnimationHandlers.STRONG_IRON_BIG_MACE_SWING.hasAnimation(localPlayer)) {
                    float progress = MtsPlayerAnimationHandlers.STRONG_IRON_BIG_MACE_SWING.getProgress(localPlayer,  partialTick);
                    MtsPlayerAnimations.STRONG_IRON_BIG_MACE_SWING.animate(playerModel, progress);
                }
            } else if (mainHandItemStack.is(MtsItems.STRONG_IRON_LONG_SHARP_KNIFE)) {
                if (MtsPlayerAnimationHandlers.STRONG_IRON_LONG_SHARP_KNIFE_SWING.hasAnimation(localPlayer)) {
                    float progress = MtsPlayerAnimationHandlers.STRONG_IRON_LONG_SHARP_KNIFE_SWING.getProgress(localPlayer,  partialTick);
                    StrongIronLongSharpKnifeSwingAnimation.STRONG_IRON_SHARP_LONG_KNIFE_SWING_ANIMATION.animate(playerModel, progress);
//                    MtsDaffiAnimator.thirdPersonAnimator()
//                            .addKeyFrame(MtsDaffiAnimator.thirdPersonAnimationKeyFrame()
//                                    .rotateXForward(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 269.0F, 0, 3, null)
//                                    .rotateYLeft(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 89.9F, 0, 3, null)
//                            )
//                            .addKeyFrame(MtsDaffiAnimator.thirdPersonAnimationKeyFrame()
//                                    .rotateXBackward(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 269.0F, 3, 6, null)
//                            )
//                            .animate(playerModel, progress);
                }
            }
        });
    }
}
