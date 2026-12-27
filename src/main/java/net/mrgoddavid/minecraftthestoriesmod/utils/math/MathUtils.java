package net.mrgoddavid.minecraftthestoriesmod.utils.math;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.geometry.ParticleVertex;
import net.mrgoddavid.minecraftthestoriesmod.utils.list.MtsNonnullElementSetLists;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.awt.*;
import java.util.List;
import java.util.Random;

/**
 * @author Mr. GodDavid
 * @since 9/27/2026
 */
public final class MathUtils {

    private static final Random RANDOM = new Random(319_283_746_583L);

    private MathUtils() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    @Deprecated
    public static <T extends Double, S extends Double> boolean pointInsidePolygon(Vec3 point, MtsNonnullElementSetLists.NonnullPairList<T, S> points) {
        int vertexCount = points.size();
        if (vertexCount < 2) return false;

        double px = point.x;
        double pz = point.z;
        boolean inside = false;
        int j = vertexCount - 1;
        for (int i = 0; i < vertexCount; i++) {
            double xi = points.get(i).first();
            double zi = points.get(i).second();
            double xj = points.get(j).first();
            double zj = points.get(j).second();
            boolean straddlesZ = (zi > pz) != (zj > pz);
            if (straddlesZ) {
                double intersectX = xi + (pz - zi) * (xj - xi) / (zj - zi);
                if (px < intersectX) {
                    inside = !inside;
                }
            }
            j = i;
        }
        return inside;
    }

    public static boolean pointInsidePolygon(Vec3 point, List<ParticleVertex> vertices) {
        int vertexCount = vertices.size();
        if (vertexCount < 2) return false;
        double px = point.x;
        double pz = point.z;
        boolean inside = false;
        int j = vertexCount - 1;
        for (int i = 0; i < vertexCount; i++) {
            double xi = vertices.get(i).x();
            double zi = vertices.get(i).z();
            double xj = vertices.get(j).x();
            double zj = vertices.get(j).z();
            boolean straddlesZ = (zi > pz) != (zj > pz);
            if (straddlesZ) {
                double intersectX = xi + (pz - zi) * (xj - xi) / (zj - zi);
                if (px < intersectX) {
                    inside = !inside;
                }
            }
            j = i;
        }
        return inside;
    }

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

    public static int rgbaToColor(int r, int g, int b, int a) {
        return r << 24 | g << 16 | b << 8 | a;
    }

    public static int argbToColor(int a, int r, int g, int b) {
        return a << 24 | r << 16 | g << 8 | b;
    }

    public static int rgbToColor(int r, int g, int b) {
        return r << 16 | g << 8 | b;
    }

    public static int rgbToRed(int rgb) {
        return rgb >> 16 & 0xFF;
    }

    public static int rgbToGreen(int rgb) {
        return rgb >> 8 & 0xFF;
    }

    public static int rgbToBlue(int rgb) {
        return rgb & 0xFF;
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

    public static double randomOffset(RandomSource random, float domain) {
        return Mth.randomBetween(random, -domain, domain);
    }

    public static boolean probability(float chance) {
        if (chance >= 0.0F && chance <= 1.0F) {
            int random = RANDOM.nextInt(0, 100) + 1;
            int maxBound = (int) (100.0F * chance);
            return random >= 1 && random <= maxBound;
        }
        MtsLogger.warn("Unrealistic chance: " + chance + " since \"chance\" exceeds the interval of [0.0F, 1.0F]!");
        return false;
    }
}
