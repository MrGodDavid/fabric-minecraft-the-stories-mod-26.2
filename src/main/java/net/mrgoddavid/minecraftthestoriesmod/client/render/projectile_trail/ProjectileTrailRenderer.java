package net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.util.List;

/**
 * @author Mr. GodDavid
 * @since 12/25/2026
 */
public class ProjectileTrailRenderer {

    private static final double BASE_WIDTH = 0.36D;
    private static final int LIFETIME_NANOS = 10;

    public static void render(PoseStack.Pose pose, VertexConsumer consumer) {
        Minecraft mc = Minecraft.getInstance();
        long currentTick = mc.level.getGameTime();
        Vec3 cameraPosition = mc.gameRenderer.mainCamera().position();
        for (ProjectileTrail trail : ProjectileTrailManager.getTrails().values()) {
            List<TrailPoint> points = trail.getPoints();
            if (points.size() < 2) continue;
            for (int i = 0; i < points.size() - 1; i++) {
                TrailPoint first = points.get(i);
                TrailPoint second = points.get(i + 1);
                float partialTick = mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
                float renderTick = currentTick + partialTick;
                float alpha1 = first.getAlpha(renderTick, LIFETIME_NANOS);
                float alpha2 = second.getAlpha(renderTick, LIFETIME_NANOS);
                if (alpha1 <= 0.0F && alpha2 <= 0.0F) continue;
                float averageAlpha = (alpha1 + alpha2) * 0.5F;
                double ribbonWidth = BASE_WIDTH * averageAlpha;
                ProjectileTrailGeometry.Quad quad = ProjectileTrailGeometry.createQuad(
                        first.position(), second.position(), cameraPosition, ribbonWidth
                );
                if (quad == null) continue;
                Vec3 a = quad.firstLeft().subtract(cameraPosition);
                Vec3 b = quad.firstRight().subtract(cameraPosition);
                Vec3 c = quad.secondRight().subtract(cameraPosition);
                Vec3 d = quad.secondLeft().subtract(cameraPosition);
                ProjectileTrailRenderer.emitVertex(consumer, pose, a, trail.getRed(), trail.getGreen(), trail.getBlue(), alpha1);
                ProjectileTrailRenderer.emitVertex(consumer, pose, b, trail.getRed(), trail.getGreen(), trail.getBlue(), alpha1);
                ProjectileTrailRenderer.emitVertex(consumer, pose, c, trail.getRed(), trail.getGreen(), trail.getBlue(), alpha2);
                ProjectileTrailRenderer.emitVertex(consumer, pose, b, trail.getRed(), trail.getGreen(), trail.getBlue(), alpha1);
                ProjectileTrailRenderer.emitVertex(consumer, pose, d, trail.getRed(), trail.getGreen(), trail.getBlue(), alpha2);
                ProjectileTrailRenderer.emitVertex(consumer, pose, c, trail.getRed(), trail.getGreen(), trail.getBlue(), alpha2);
            }
        }
    }

    private static void emitVertex(VertexConsumer consumer, PoseStack.Pose pose, Vec3 pos, int red, int green, int blue, float alpha) {
        int a = Mth.clamp(Math.round(alpha * 255.0F), 0, 255);
        consumer.addVertex(pose, (float) pos.x, (float) pos.y, (float) pos.z).setColor(red, green, blue, a);
    }

    private ProjectileTrailRenderer() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
