package net.mrgoddavid.minecraftthestoriesmod.client.model.effects.animation;

import net.mrgoddavid.minecraftthestoriesmod.client.model.effects.MtsDaffiAnimator;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * Generated from a Blender Action.
 * @author Mr. GodDavid
 */
public final class SillyTestingAnimation {

    public static final MtsDaffiAnimator.ThirdPersonAnimationBuilder ARM_TEST_ANIMATION =
            MtsDaffiAnimator.thirdPersonAnimator()
                    .addKeyFrame(MtsDaffiAnimator.thirdPersonAnimationKeyFrame()
                            .rotateHorizontallyZRight(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 0.000337F, 0, 4, null)
                            .rotateYLeft(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 0.000339F, 0, 4, null)
                            .rotateXForward(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 90.425885F, 0, 4, null)
                            .rotateHorizontallyZLeft(MtsDaffiAnimator.Part.LEFT_ARM, 0.0F, 0.000130F, 0, 4, null)
                            .rotateYRight(MtsDaffiAnimator.Part.LEFT_ARM, 0.0F, 0.000133F, 0, 4, null)
                            .rotateXForward(MtsDaffiAnimator.Part.LEFT_ARM, 0.0F, 91.103051F, 0, 4, null)
                            .moveBackward(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 5.740252F, 0, 4, null)
                            .moveUp(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 13.858194F, 0, 4, null)
                            .moveRight(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 20.000000F, 0, 4, null)
                            .rotateXForward(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 84.098541F, 0, 4, null)
                            .rotateXForward(MtsDaffiAnimator.Part.LEFT_LEG, 0.0F, 84.101854F, 0, 4, null)
                    )
                    .addKeyFrame(MtsDaffiAnimator.thirdPersonAnimationKeyFrame()
                            .rotateXBackward(MtsDaffiAnimator.Part.BODY, 0.0F, 45.000001F, 0, 8, null)
                    )
                    .addKeyFrame(MtsDaffiAnimator.thirdPersonAnimationKeyFrame()
                            .rotateHorizontallyZLeft(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 0.000337F, 4, 8, null)
                            .rotateYRight(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 0.000339F, 4, 8, null)
                            .rotateXBackward(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 90.425885F, 4, 8, null)
                            .rotateHorizontallyZRight(MtsDaffiAnimator.Part.LEFT_ARM, 0.0F, 0.000130F, 4, 8, null)
                            .rotateYLeft(MtsDaffiAnimator.Part.LEFT_ARM, 0.0F, 0.000133F, 4, 8, null)
                            .rotateXBackward(MtsDaffiAnimator.Part.LEFT_ARM, 0.0F, 91.103051F, 4, 8, null)
                            .rotateXBackward(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 84.098541F, 4, 8, null)
                            .rotateXBackward(MtsDaffiAnimator.Part.LEFT_LEG, 0.0F, 84.101854F, 4, 8, null)
                    )
                    .addKeyFrame(MtsDaffiAnimator.thirdPersonAnimationKeyFrame()
                            .moveForward(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 5.740252F, 4, 16, null)
                            .moveDown(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 13.858194F, 4, 16, null)
                            .moveLeft(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 20.000000F, 4, 16, null)
                    )
                    .addKeyFrame(MtsDaffiAnimator.thirdPersonAnimationKeyFrame()
                            .rotateXForward(MtsDaffiAnimator.Part.BODY, 0.0F, 45.000001F, 8, 12, null)
                            .rotateYRight(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 69.613418F, 8, 12, null)
                            .rotateYLeft(MtsDaffiAnimator.Part.LEFT_ARM, 0.0F, 44.871751F, 8, 12, null)
                            .rotateYRight(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 63.317684F, 8, 12, null)
                            .rotateYLeft(MtsDaffiAnimator.Part.LEFT_LEG, 0.0F, 65.367410F, 8, 12, null)
                    )
                    .addKeyFrame(MtsDaffiAnimator.thirdPersonAnimationKeyFrame()
                            .rotateYLeft(MtsDaffiAnimator.Part.RIGHT_ARM, 0.0F, 69.613418F, 12, 16, null)
                            .rotateYRight(MtsDaffiAnimator.Part.LEFT_ARM, 0.0F, 44.871751F, 12, 16, null)
                            .rotateYLeft(MtsDaffiAnimator.Part.RIGHT_LEG, 0.0F, 63.317684F, 12, 16, null)
                            .rotateYRight(MtsDaffiAnimator.Part.LEFT_LEG, 0.0F, 65.367410F, 12, 16, null)
                    );

    private SillyTestingAnimation() {
        ErrorMessageBuilder.infoAndThrow(
                SillyTestingAnimation.class,
                ThrowReason.INSTANTIATE_UTIL_CLASS
        );
    }
}
