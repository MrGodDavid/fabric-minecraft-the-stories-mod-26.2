package net.mrgoddavid.minecraftthestoriesmod.world.worldgen.structure;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;

/**
 * @author Mr. GodDavid
 * @since 11/16/2026
 */
public final class MtsStructureKeys {

    public static final ResourceKey<Structure> ABANDONED_HAY_WAGON = register("abandoned_hay_wagon");
    public static final ResourceKey<Structure> TEST_BEACONS = register("test_beacons");
    public static final ResourceKey<Structure> HEROBRINE_GREAT_DUNGEON = register("hdg_room");

    private static ResourceKey<Structure> register(String name) {
        return ResourceKey.create(Registries.STRUCTURE, Constants.modId(name));
    }

    public static void register() {
        MtsLogger.info("Custom Structure Keys");
    }

    private MtsStructureKeys() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
