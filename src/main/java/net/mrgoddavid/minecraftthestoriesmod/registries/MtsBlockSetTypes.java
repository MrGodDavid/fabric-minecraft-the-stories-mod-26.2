package net.mrgoddavid.minecraftthestoriesmod.registries;

import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;

/**
 * @author Mr. GodDavid
 * @since 12/28/2026
 */
public final class MtsBlockSetTypes {

    public static final BlockSetType ANCIENT_OAK = register("ancient_oak");
    public static final BlockSetType LEMON = register("lemon");
    public static final BlockSetType COMPRESSED_WOOD = register("compressed_wood");

    private static BlockSetType register(String blockTypeName) {
        return new BlockSetTypeBuilder().register(Constants.modId(blockTypeName));
    }

    private MtsBlockSetTypes() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    public static void register() {
        MtsLogger.info("Custom Block Set Types");
    }
}
