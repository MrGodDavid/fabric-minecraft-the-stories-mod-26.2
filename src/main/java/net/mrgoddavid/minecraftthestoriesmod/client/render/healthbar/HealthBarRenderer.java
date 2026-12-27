package net.mrgoddavid.minecraftthestoriesmod.client.render.healthbar;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.EntityTypes;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;
import org.joml.Quaternionf;

/**
 * @author Mr. GodDavid
 * @since 12/26/2026
 */
public class HealthBarRenderer {

    private static final float MAX_RENDER_DISTANCE = 32.0F;
    private static final float MAX_RENDER_DISTANCE_SQ = MAX_RENDER_DISTANCE * MAX_RENDER_DISTANCE;
    private static final float BAR_WIDTH = 40.0F;
    private static final float BAR_HEIGHT = 4.0F;
    private static final float BAR_SCALE = 0.025F;
    private static final float VERTICAL_OFFSET = 0.5F;
    private static final int BACKGROUND_COLOR = MathUtils.rgbToColor(99, 99, 99);
    private static final int HEALTH_GREEN = MathUtils.rgbToColor(0, 255, 0);
    private static final int HEALTH_YELLOW = MathUtils.rgbToColor(255, 255, 0);
    private static final int HEALTH_RED = MathUtils.rgbToColor(255, 0, 0);

    private HealthBarRenderer() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    public static void render(LivingEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state.isInvisible) return;
        if (state.entityType == EntityTypes.PLAYER) return;
        if (state.distanceToCameraSq > MAX_RENDER_DISTANCE_SQ) return;
        if (!(state instanceof HealthBarRenderState healthBarRenderState)) return;

        float maxHealth = healthBarRenderState.mts$getMaxHealth();
        float health = healthBarRenderState.mts$getCurrentHealth();
        if (maxHealth <= 0.0F || health <= 0.0F) return;
        if (maxHealth == health) return;

        float healthPercentage = Math.clamp(health / maxHealth, 0.0F, 1.0F);
        int healthColor = HealthBarRenderer.getHealthColor(healthPercentage);
        poseStack.pushPose();
        poseStack.translate(0.0, state.boundingBoxHeight + VERTICAL_OFFSET, 0.0);
        poseStack.mulPose(new Quaternionf(camera.orientation));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        poseStack.scale(-BAR_SCALE, -BAR_SCALE, BAR_SCALE);
        submitNodeCollector.submitCustomGeometry(
                poseStack,
                RenderTypes.debugQuads(),
                ((pose, consumer) -> {
                    float halfWidth = BAR_WIDTH / 2.0F;
                    float filledWidth = BAR_WIDTH * healthPercentage;
                    float filledRight = -halfWidth + filledWidth;
                    if (filledWidth > 0.0F) {
                        HealthBarRenderer.drawQuad(consumer, pose, -halfWidth, 0.0F, filledRight, BAR_HEIGHT, 0.0F, healthColor);
                    }
                    if (filledRight < halfWidth) {
                        HealthBarRenderer.drawQuad(consumer, pose, filledRight, 0.0F, halfWidth, BAR_HEIGHT, 0.0F, BACKGROUND_COLOR);
                    }
                })
        );
        poseStack.popPose();
    }

    private static void drawQuad(VertexConsumer consumer, PoseStack.Pose pose, float minX, float minY, float maxX, float maxY, float z, int healthColor) {
        consumer.addVertex(pose, minX, minY, z).setColor(MathUtils.rgbToRed(healthColor), MathUtils.rgbToGreen(healthColor), MathUtils.rgbToBlue(healthColor), 255);
        consumer.addVertex(pose, minX, maxY, z).setColor(MathUtils.rgbToRed(healthColor), MathUtils.rgbToGreen(healthColor), MathUtils.rgbToBlue(healthColor), 255);
        consumer.addVertex(pose, maxX, maxY, z).setColor(MathUtils.rgbToRed(healthColor), MathUtils.rgbToGreen(healthColor), MathUtils.rgbToBlue(healthColor), 255);
        consumer.addVertex(pose, maxX, minY, z).setColor(MathUtils.rgbToRed(healthColor), MathUtils.rgbToGreen(healthColor), MathUtils.rgbToBlue(healthColor), 255);
    }

    private static int getHealthColor(float healthPercentage) {
        if (healthPercentage >= 0.6F) {
            return HEALTH_GREEN;
        } else if (0.3F <= healthPercentage) {
            return HEALTH_YELLOW;
        }
        return HEALTH_RED;
    }
}
