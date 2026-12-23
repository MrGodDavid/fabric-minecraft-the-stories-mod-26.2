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
import java.util.function.Predicate;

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

    public static @NonNull String renderTypeID(String name, Identifier texture) {
        return Constants.modId(name + texture.getNamespace() + "/" + texture.getPath()).toString();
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
