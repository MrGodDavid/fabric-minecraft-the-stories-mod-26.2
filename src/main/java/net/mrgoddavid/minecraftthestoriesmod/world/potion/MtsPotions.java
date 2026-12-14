package net.mrgoddavid.minecraftthestoriesmod.world.potion;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;

/**
 * @author Mr. GodDavid
 * @since 12/11/2026
 */
public final class MtsPotions {

    public static final Holder<Potion> PUBLIC_ENEMY_POTION = register("public_enemy_potion", new Potion(
            "public_enemy_potion", new MobEffectInstance(MtsMobEffects.PUBLIC_ENEMY, 1200, 0, false, true, true)
    ));

    public static final Holder<Potion> ENTICING_POTION = register("enticing_potion", new Potion(
            "enticing_potion", new MobEffectInstance(MtsMobEffects.ENTICING_OF_CHERRINIA, 1200, 0, false, true, true)
    ));

    private static Holder<Potion> register(String name, Potion potion) {
        return Registry.registerForHolder(BuiltInRegistries.POTION, Constants.modId(name), potion);
    }

    public static void register() {
        MtsLogger.info("Custom Potions");
    }
}
