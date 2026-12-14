package net.mrgoddavid.minecraftthestoriesmod.utils.mod;

import com.google.common.collect.Lists;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.mrgoddavid.minecraftthestoriesmod.MinecraftTheStoriesMod;
import net.mrgoddavid.minecraftthestoriesmod.utils.directory.Directory;
import net.mrgoddavid.minecraftthestoriesmod.utils.list.MtsElementSets;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * @author Mr. GodDavid
 * @since 9/7/2026
 */
@SuppressWarnings({"SpellCheckingInspection"})
public final class Constants {

    public static void initialize() {
        MtsLogger.init("Constants");
        Universal.initialize();
    }

    public static String modRecipe(@NonNull final String name) {
        return MinecraftTheStoriesMod.MOD_ID + ":" + name;
    }

    /**
     * Creates an identifier that combines mod id as namespace and path.
     * <pre>{@code minecraft-the-stories-mod:path}</pre>
     *
     * @param path of the thing in mod.
     * @return the identifier of the path.
     */
    public static Identifier modId(@NonNull final String path) {
        return Identifier.fromNamespaceAndPath(MinecraftTheStoriesMod.MOD_ID, path);
    }

    /**
     * Creates an identifier with Minecraft's default namespace and path.
     * <pre>{@code minecraft:path}</pre>
     *
     * @param path of the thing in mod.
     * @return the identifier of the thing with Minecraft's default namespace.
     */
    public static Identifier defaultId(@NonNull final String path) {
        return Identifier.withDefaultNamespace(path);
    }

    public static String keyMappingName(String name) {
        return "key." + MinecraftTheStoriesMod.MOD_ID + "." + name;
    }

    public static Identifier hudTextureId(@NonNull final String name) {
        return Constants.modId(Constants.Paths.PATH_TO_HUD_TEXTURES.toString().concat(name).concat(".png"));
    }

    /**
     * @author Mr. GodDavid
     * @since 11/25/2026
     */
    public static final class BIOMES {

        public static final List<ResourceKey<Biome>> DESERT_BIOMES = Lists.newArrayList(
                Biomes.DESERT
        );

        public static final List<ResourceKey<Biome>> BADLAND_BIOMES = Lists.newArrayList(
                Biomes.BADLANDS, Biomes.WOODED_BADLANDS, Biomes.ERODED_BADLANDS
        );

        public static final List<ResourceKey<Biome>> SNOWY_BIOMES = Lists.newArrayList(
                Biomes.SNOWY_BEACH, Biomes.SNOWY_PLAINS, Biomes.SNOWY_SLOPES, Biomes.SNOWY_TAIGA
        );

        public static final List<ResourceKey<Biome>> SAVANNA_BIOMES = Lists.newArrayList(
                Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA
        );
    }

    /**
     * @author Mr. GodDavid
     * @since 10/31/2026
     */
    public static final class GUI {

        public static final int GUI_SCALE_WIDTH = 427;
        public static final int GUI_SCALE_HEIGHT = 240;
    }

    public static final class Paths {

        public static final Directory PATH_TO_PARTICLE_ATLAS = Directory.builder()
                .src().main_dir().resources()
                .assets()
                .minecraft_the_stories_mod()
                .textures()
                .atlases().build();

        public static final Directory PATH_TO_PARTICLE_FRAMES = Directory.builder()
                .src().main_dir().resources()
                .assets()
                .minecraft_the_stories_mod()
                .textures()
                .particle()
                .build();

        public static final Directory PATH_TO_HUD_TEXTURES = Directory.builder()
                .textures()
                .gui()
                .sprites()
                .hud()
                .build();
    }

    /**
     * @author Mr. GodDavid
     * @since 10/11/2026
     */
    public static final class Math {

        public static final double SQRT_3 = 1.732050808;
    }

    /**
     * @author Mr. GodDavid
     * @since 10/8/2026
     */
    public static final class ParticleSpawnOffsets {

        @SuppressWarnings("unchecked")
        public static final MtsElementSets.Pair<Double, Double>[] REGULAR_PENTAGON_CORNERS = new MtsElementSets.Pair[]{
                new MtsElementSets.Pair<>(0.0D, 1.0D),
                new MtsElementSets.Pair<>(0.95105652D, 0.30901699D),
                new MtsElementSets.Pair<>(0.58778525D, -0.80901699D),
                new MtsElementSets.Pair<>(-0.58778525D, -0.80901699D),
                new MtsElementSets.Pair<>(-0.95105652D, 0.30901699D)
        };

        @SuppressWarnings("unchecked")
        public static final MtsElementSets.Pair<Double, Double>[] REGULAR_HEXAGON_CORNERS = new MtsElementSets.Pair[]{
                new MtsElementSets.Pair<>(0.0D, 1.0D),
                new MtsElementSets.Pair<>(0.86602540D, 0.5D),
                new MtsElementSets.Pair<>(0.86602540D, -0.5D),
                new MtsElementSets.Pair<>(0.0D, -1.0D),
                new MtsElementSets.Pair<>(-0.86602540D, -0.5D),
                new MtsElementSets.Pair<>(-0.86602540D, 0.5D)
        };

        @SuppressWarnings("unchecked")
        public static final MtsElementSets.Pair<Double, Double>[] REGULAR_OCTAGON_CORNERS = new MtsElementSets.Pair[]{
                new MtsElementSets.Pair<>(0.0D, 1.0D),
                new MtsElementSets.Pair<>(0.70710678D, 0.70710678D),
                new MtsElementSets.Pair<>(1.0D, 0.0D),
                new MtsElementSets.Pair<>(0.70710678D, -0.70710678D),
                new MtsElementSets.Pair<>(0.0D, -1.0D),
                new MtsElementSets.Pair<>(-0.70710678D, -0.70710678D),
                new MtsElementSets.Pair<>(-1.0D, 0.0D),
                new MtsElementSets.Pair<>(-0.70710678D, 0.70710678D)
        };

        @SuppressWarnings("unchecked")
        public static final MtsElementSets.Pair<Double, Double>[] EIGHT_DIR_OFFSET = new MtsElementSets.Pair[]{
                new MtsElementSets.Pair<>(0.0d, 1.0d),
                new MtsElementSets.Pair<>(0.7071067812d, 0.7071067812d),
                new MtsElementSets.Pair<>(1.0d, 0.0d),
                new MtsElementSets.Pair<>(0.7071067812d, -0.7071067812d),
                new MtsElementSets.Pair<>(0.0d, -1.0d),
                new MtsElementSets.Pair<>(-0.7071067812d, -0.7071067812d),
                new MtsElementSets.Pair<>(-1.0d, 0.0d),
                new MtsElementSets.Pair<>(-0.7071067812d, 0.7071067812d),
        };

        @SuppressWarnings("unchecked")
        public static final MtsElementSets.Pair<Double, Double>[] SIXTEEN_DIR_OFFSET = new MtsElementSets.Pair[]{
                new MtsElementSets.Pair<>(0.0d, 1.0d),
                new MtsElementSets.Pair<>(0.382683432d, 0.923879533d),
                new MtsElementSets.Pair<>(0.707106781d, 0.707106781d),
                new MtsElementSets.Pair<>(0.923879533d, 0.382683432d),
                new MtsElementSets.Pair<>(1.000000000d, 0.000000000d),
                new MtsElementSets.Pair<>(0.923879533d, -0.382683432d),
                new MtsElementSets.Pair<>(0.707106781d, -0.707106781d),
                new MtsElementSets.Pair<>(0.382683432d, -0.923879533d),
                new MtsElementSets.Pair<>(0.0d, -1.0d),
                new MtsElementSets.Pair<>(-0.382683432d, -0.923879533d),
                new MtsElementSets.Pair<>(-0.707106781d, -0.707106781d),
                new MtsElementSets.Pair<>(-0.923879533d, -0.382683432d),
                new MtsElementSets.Pair<>(-1.000000000d, 0.000000000d),
                new MtsElementSets.Pair<>(-0.923879533d, 0.382683432d),
                new MtsElementSets.Pair<>(-0.707106781d, 0.707106781d),
                new MtsElementSets.Pair<>(-0.382683432d, 0.923879533d)
        };

        @SuppressWarnings("unchecked")
        public static final MtsElementSets.Pair<Double, Double>[] SQUARE_CORNER_OFFSET = new MtsElementSets.Pair[]{
                new MtsElementSets.Pair<>(1.0d, 1.0d),
                new MtsElementSets.Pair<>(1.0d, -1.0d),
                new MtsElementSets.Pair<>(-1.0d, -1.0d),
                new MtsElementSets.Pair<>(-1.0d, 1.0d)
        };

        @SuppressWarnings("unchecked")
        public static final MtsElementSets.Pair<Double, Double>[] SQUARE_EIGHT_PARTICLE_OFFSET = new MtsElementSets.Pair[]{
                new MtsElementSets.Pair<>(1.0d, 1.0d),
                new MtsElementSets.Pair<>(1.0d, 0.0d),
                new MtsElementSets.Pair<>(1.0d, -1.0d),
                new MtsElementSets.Pair<>(0.0d, -1.0d),
                new MtsElementSets.Pair<>(-1.0d, -1.0d),
                new MtsElementSets.Pair<>(-1.0d, 0.0d),
                new MtsElementSets.Pair<>(-1.0d, 1.0d),
                new MtsElementSets.Pair<>(0.0d, 1.0d)
        };

        @SuppressWarnings("unchecked")
        public static final MtsElementSets.Pair<Double, Double>[] EQUILIBRIUM_TRIANGLE_VERTEX_OFFSET = new MtsElementSets.Pair[]{
                new MtsElementSets.Pair<>(-0.5d, -Math.SQRT_3 / 6.0d),
                new MtsElementSets.Pair<>(0.5d, -Math.SQRT_3 / 6.0d),
                new MtsElementSets.Pair<>(0.0d, Math.SQRT_3 / 3.0d),
        };
    }

    /**
     * @author Mr. GodDavid
     * @since 9/13/2026
     */
    public static final class Universal {

        private static void initialize() {
            MtsLogger.init("Universal Constants");
        }

        public static final int AGE_NEW_BORN = 0;
        public static final int LINE_LENGTH = 40;
        public static final int MAX_FOOD_POINTS = 20;
        public static final double EPISOLON_SQ = com.mrgoddavid.utils.Constants.EPSILON * com.mrgoddavid.utils.Constants.EPSILON;

        /**
         * A placeholder for int values. Value: {@link Integer#MAX_VALUE}.
         */
        public static final int INTEGER_PLACEHOLDER = Integer.MAX_VALUE;
        /**
         * A placeholder for double values. Value: {@link Double#NaN}.
         */
        public static final double DOUBLE_PLACEHOLDER = Double.NaN;
        /**
         * A placeholder for float values. Value: {@link Float#NaN}.
         */
        public static final float FLOAT_PLACEHOLDER = Float.NaN;
        /**
         * A placeholder for long values. Value: {@link Long#MAX_VALUE}.
         */
        public static final long LONG_PLACEHOLDER = Long.MAX_VALUE;

        public static final Component[] SHIFT_DOWN_TOOLTIP_INFORMATION = new Component[]{Component.translatable("tooltip.minecraft-the-stories-mod.shift_down")};

        @Deprecated
        public static Ingredient nullIngredient() {
            return Ingredient.of(Blocks.BARRIER);
        }

        private Universal() {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
        }
    }

    private Constants() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
