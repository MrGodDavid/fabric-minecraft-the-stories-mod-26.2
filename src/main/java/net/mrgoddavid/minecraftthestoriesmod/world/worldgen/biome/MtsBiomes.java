package net.mrgoddavid.minecraftthestoriesmod.world.worldgen.biome;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.ConcurrentHolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.world.worldgen.biome.region.OverworldRegion;
import terrablender.api.Regions;

/**
 * WIP
 *
 * @author Mr. GodDavid
 * @since 11/22/2026
 */
@SuppressWarnings("SpellCheckingInspection")
public class MtsBiomes {

    public static final ResourceKey<Biome> DENSE_OAKLIN = registerBiomeRK("dense_oakilin");

    public static void bootstrap(BootstrapContext<Biome> context) {
        var carvers = context.lookup(Registries.CARVER);
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

    }

    private static ResourceKey<Biome> registerBiomeRK(String biomeName) {
        return ResourceKey.create(Registries.BIOME, Constants.modId(biomeName));
    }

    public static void register() {
        MtsLogger.info("Custom Biomes");

        Regions.register(new OverworldRegion(Constants.modId("mts_overworld"), 20));
    }
}
