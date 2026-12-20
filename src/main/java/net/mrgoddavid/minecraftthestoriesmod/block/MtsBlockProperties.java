package net.mrgoddavid.minecraftthestoriesmod.block;

import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 12/19/2026
 */
public final class MtsBlockProperties {

    public static final IntegerProperty WOODLIN_POT_FULLNESS = IntegerProperty.create("woodlin_pot_fullness", 0, 3);

    private MtsBlockProperties() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
