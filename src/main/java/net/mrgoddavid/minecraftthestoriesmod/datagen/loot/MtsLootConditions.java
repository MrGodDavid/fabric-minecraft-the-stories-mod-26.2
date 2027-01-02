package net.mrgoddavid.minecraftthestoriesmod.datagen.loot;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.mrgoddavid.minecraftthestoriesmod.MinecraftTheStoriesMod;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;

/**
 * @author Mr. GodDavid
 * @since 1/1/2027
 */
public final class MtsLootConditions {

    public static void register() {
//        register("adjacent_block", AdjacentBlockCondition.MAP_CODEC);

        MinecraftTheStoriesMod.LOGGER.info(
                "Registering custom loot conditions..."
        );

        register("adjacent_block", AdjacentBlockCondition.MAP_CODEC);

        MinecraftTheStoriesMod.LOGGER.info(
                "Custom loot conditions registered!"
        );
    }

    private static <L extends LootItemCondition> void register(String name, MapCodec<L> mapCodec) {
        Registry.register(BuiltInRegistries.LOOT_CONDITION_TYPE, Constants.modId(name), mapCodec);
    }

    private MtsLootConditions() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
