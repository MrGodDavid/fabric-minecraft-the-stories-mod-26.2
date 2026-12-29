package net.mrgoddavid.minecraftthestoriesmod.registries;

import net.minecraft.core.dispenser.BoatDispenseItemBehavior;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.DispenserBlock;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItems;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTypes;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 12/28/2026
 */
public final class MtsDispenseItemBehavior {

    private MtsDispenseItemBehavior() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    public static void register() {
        MtsLogger.info("Custom Dispenser Item Behaviors");

        registerDispenserBoatItemBehavior(MtsItems.ANCIENT_OAK_BOAT, MtsEntityTypes.ANCIENT_OAK_BOAT);
        registerDispenserChestBoatItemBehavior(MtsItems.ANCIENT_OAK_CHEST_BOAT, MtsEntityTypes.ANCIENT_OAK_CHEST_BOAT);
    }

    private static void registerDispenserBoatItemBehavior(ItemLike boat, EntityType<Boat> boatEntity) {
        DispenserBlock.registerBehavior(boat, new BoatDispenseItemBehavior(boatEntity));
    }

    private static void registerDispenserChestBoatItemBehavior(ItemLike boat, EntityType<ChestBoat> boatEntity) {
        DispenserBlock.registerBehavior(boat, new BoatDispenseItemBehavior(boatEntity));
    }
}
