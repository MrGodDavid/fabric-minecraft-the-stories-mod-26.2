package net.mrgoddavid.minecraftthestoriesmod.registries;

import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;

/**
 * @author Mr. GodDavid
 * @since 12/28/2026
 */
public final class MtsWoodTypes {

    public static final WoodType ANCIENT_OAK = register("ancient_oak", MtsBlockSetTypes.ANCIENT_OAK);

    private static WoodType register(final String name, final BlockSetType blockSetType) {
        return new WoodTypeBuilder().register(Constants.modId(name), blockSetType);
    }

    public static void register() {
        MtsLogger.info("MTS Custom Wood Types");
    }

    private MtsWoodTypes() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
