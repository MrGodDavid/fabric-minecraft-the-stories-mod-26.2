package net.mrgoddavid.minecraftthestoriesmod.client.model.effects;

import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 11/29/2026
 */
public class MtsPlayerAnimationHandlers {

    public static final MtsAnimationHandler STRONG_IRON_BIG_MACE_SWING = new MtsAnimationHandler(20);
    public static final MtsAnimationHandler STRONG_IRON_LONG_SHARP_KNIFE_SWING =  new MtsAnimationHandler(20);

    private MtsPlayerAnimationHandlers() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
