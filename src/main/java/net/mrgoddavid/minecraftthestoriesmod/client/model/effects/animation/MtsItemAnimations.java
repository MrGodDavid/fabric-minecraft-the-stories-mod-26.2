package net.mrgoddavid.minecraftthestoriesmod.client.model.effects.animation;

import net.mrgoddavid.minecraftthestoriesmod.client.model.effects.MtsDaffiAnimator;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 *
 * @author Mr. GodDavid
 * @since 10/24/2026
 */
public final class MtsItemAnimations {

    public static final MtsDaffiAnimator.HeldItemAnimationBuilder CUDGEL_ANIMATION = MtsDaffiAnimator.heldItemAnimator()
            .addKeyFrame(MtsDaffiAnimator.FPInHandAnimKeyFrame()
                    .moveRight(0.0f, 0.2f, 0, 4, null)
                    .moveUp(0.0f, 2.0f, 0, 4, null)
                    .rotateXBackward(0.0f, 45.0f, 0, 4, null)
            )
            .addKeyFrame(MtsDaffiAnimator.FPInHandAnimKeyFrame()
                    .moveLeft(0.0f, 0.4f, 4, 12, null)
                    .moveDown(0.0f, 0.2f, 4, 12, null)
                    .moveForward(0.0f, 1.0f, 4, 12, null)
                    .rotateXForward(0.0f, 90.0f, 4, 12, null)
                    .rotateHorizontallyZLeft(0.0f, 30.0f, 4, 12, null)
                    .expandLeft(1.0F, 2.0F, 4, 12, null)
                    .expandLongitudinally(1.0F, 2.0F, 4, 12, null)
            );

    private MtsItemAnimations() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
