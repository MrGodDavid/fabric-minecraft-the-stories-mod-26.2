package net.mrgoddavid.minecraftthestoriesmod.utils.math;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.awt.*;
import java.util.List;

/**
 * @author Mr. GodDavid
 * @since 9/27/2026
 */
public final class MathUtils {

    private MathUtils() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

//    public static Vec3 slerp(Vector3f a, Vector3f b, float t) {
//        Vector3f aHat = new Vector3f(a).normalize();
//        Vector3f bHat = new Vector3f(b).normalize();
//        float dot = Math.clamp(aHat.dot(bHat), -1.0F, 1.0F);
//        float theta = (float) Math.acos(dot);
//        if (theta < 1.0E-6F) {
//            return new Vec3(new Vector3f(aHat).lerp(bHat, t).normalize());
//        }
//        float sinTheta = (float) Math.sin(theta);
//        float c = (float) (Math.sin((1.0F - t) * theta) / sinTheta);
//        float d = (float) (Math.sin(t * theta) / sinTheta);
//        Vector3f v = new Vector3f(aHat).mul(c).add(new Vector3f(bHat).mul(d)).normalize();
//        return new Vec3(v);
//    }

    public static double magnitudeSqOf(Vec3 v) {
        return v.x() * v.x() + v.y() * v.y() + v.z() * v.z();
    }

    public static int hexToColor(String hex) {
        Color color = Color.decode(hex);
        return argbToColor(255, color.getRed(), color.getGreen(), color.getBlue());
    }

    public static int rgbaToArgb(int rgba) {
        int r = (rgba >> 24) & 0xFF;
        int g = (rgba >> 16) & 0xFF;
        int b = (rgba >> 8) & 0xFF;
        int a = rgba & 0xFF;
        return argbToColor(a, r, g, b);
    }

    public static int argbToColor(int a, int r, int g, int b) {
        return a << 24 | r << 16 | g << 8 | b;
    }

    public static float linearInterpolation(float x, float originalMin, float originalMax, float targetMin, float targetMax) {
        float progress = x - originalMin;
        float targetDifference = targetMax - targetMin;
        float originalDifference = originalMax - originalMin;
        float calculated = (targetMin + (progress * targetDifference) / originalDifference);
        return Mth.clamp(calculated, targetMin, targetMax);
    }

    public static float degreeToRadians(double degrees) {
        return (float) (degrees * Math.PI / 180.0F);
    }

    public static List<BlockPos> getSixDirections(BlockPos pos) {
        return List.of(pos.above(), pos.below(), pos.east(), pos.north(), pos.south(), pos.west());
    }
}
