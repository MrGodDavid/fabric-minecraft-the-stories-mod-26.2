package net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.mrgoddavid.minecraftthestoriesmod.component.MtsDataComponentTypes;
import net.mrgoddavid.minecraftthestoriesmod.event.content.thirst.ThirstHolder;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.HydrationData;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.world.food.DietaryWaterProperties;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 10/2/2026
 */
public class HydratableItem extends BlockItem {

    public HydratableItem(DietaryWaterProperties dietaryWaterProperties, final Block block, final Item.Properties properties) {
        super(block, properties.component(MtsDataComponentTypes.DIETARY_WATER, dietaryWaterProperties));
    }

    public HydratableItem(DietaryWaterProperties dietaryWaterProperties, Properties properties) {
        this(dietaryWaterProperties, Blocks.AIR, properties);
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level level, Player player, @NonNull InteractionHand hand) {
        if (player.isCreative()) {
            player.startUsingItem(hand);
            return InteractionResult.CONSUME;
        }

        HydrationData hydrationData = ((ThirstHolder) player).mts$getThirstManager();
        boolean isHungerFull = player.getFoodData().getFoodLevel() >= Constants.Universal.MAX_FOOD_POINTS;
        boolean isHydrationFull = hydrationData.isHydrationFull();
        if (isHungerFull && isHydrationFull) {
            return InteractionResult.FAIL;
        }
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }
}
