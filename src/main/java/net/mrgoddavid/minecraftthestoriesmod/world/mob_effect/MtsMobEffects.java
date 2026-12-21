package net.mrgoddavid.minecraftthestoriesmod.world.mob_effect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.content.*;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 10/9/2026
 */
@SuppressWarnings("SpellCheckingInspection")
public final class MtsMobEffects {

    public static final Holder<MobEffect> PUBLIC_ENEMY = registerMobEffect("public_enemy", new PublicEnemyEffect(MobEffectCategory.NEUTRAL, 0x942610));
    public static final Holder<MobEffect> LEECH_OF_OAKIE = registerMobEffect("leech_of_oakie", new LeechOfOakieEffect(MobEffectCategory.HARMFUL, 0xD8FF14));
    public static final Holder<MobEffect> ENERGETIC = registerMobEffect("energetic", new EnergeticEffect(MobEffectCategory.BENEFICIAL, 0xE8C613));
    public static final Holder<MobEffect> PLODDING_OF_ACACIANIA = registerMobEffect("plodding_of_acaciania", new PloddingOfAcacianiaEffect(MobEffectCategory.HARMFUL, 0x750006));
    public static final Holder<MobEffect> THIRSTY = registerMobEffect("thirsty", new ThirstyEffect(MobEffectCategory.HARMFUL, 0x637715));
    public static final Holder<MobEffect> CRAWLING_OF_BIRCHIA = registerMobEffect("crawling_of_birchia", new CrawlingOfBirchiaEffect(MobEffectCategory.HARMFUL, 0xBB8A5B));
    public static final Holder<MobEffect> ENTICING_OF_CHERRINIA = registerMobEffect("enticing_of_cherrinia", new EnticingOfCherriniaEffect(MobEffectCategory.HARMFUL, 0xC612E6));
    public static final Holder<MobEffect> HYDRATION = registerMobEffect("hydration", new HydrationEffect(MobEffectCategory.BENEFICIAL, 0x008DB8));

    private static @NonNull Holder<MobEffect> registerMobEffect(String name, MobEffect effect) {
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Constants.modId(name), effect);
    }

    public static void register() {
        MtsLogger.info("Custom Mob Effects");
    }

    private MtsMobEffects() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
