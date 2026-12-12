package net.mrgoddavid.minecraftthestoriesmod.networking.manager;

import net.minecraft.world.entity.player.Player;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;

/**
 * @author Mr. GodDavid
 * @since 9/17/2026
 */
public class ThirstClientManager {

    private static int thirst = ThirstManager.MAX_HYDRATION;
    private static boolean hasThirstyEffect = false;

    private ThirstClientManager() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    public static int getThirst() {
        return thirst;
    }

    public static void setThirst(int thirst) {
        ThirstClientManager.thirst = thirst;
    }

    public static boolean hasThirstyEffect() {
        return hasThirstyEffect;
    }

    public static void tick(Player player) {
        setHasThirstyEffect(player.hasEffect(MtsMobEffects.THIRSTY));
    }

    public static void setHasThirstyEffect(boolean hasThirstyEffect) {
        ThirstClientManager.hasThirstyEffect = hasThirstyEffect;
    }

    public static void reset() {
        thirst = ThirstManager.MAX_HYDRATION;
        hasThirstyEffect = false;
    }
}
