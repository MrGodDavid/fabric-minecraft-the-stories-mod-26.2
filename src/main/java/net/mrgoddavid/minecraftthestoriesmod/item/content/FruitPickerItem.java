package net.mrgoddavid.minecraftthestoriesmod.item.content;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.mrgoddavid.minecraftthestoriesmod.block.content.nature.FruitTreeLeavesBlock;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * @author Mr. GodDavid
 * @since 12/2/2026
 */
public class FruitPickerItem extends Item {

    public FruitPickerItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        if (!level.isClientSide()) {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() instanceof FruitTreeLeavesBlock) {
                FruitTreeLeavesBlock.TYPE growthStage = state.getValue(FruitTreeLeavesBlock.GROWTH_STATE);
                if (growthStage == FruitTreeLeavesBlock.TYPE.MATURED) {
                    if (level instanceof ServerLevel serverLevel) {
                        List<ItemStack> drops = Block.getDrops(state, serverLevel, pos, null, context.getPlayer(), context.getItemInHand());
                        drops.forEach(drop -> Block.popResource(serverLevel, pos, drop));
                        // must set all values into ONE blockstate, otherwise Minecraft will override all previous ones.
                        BlockState blockState = state
                                .setValue(FruitTreeLeavesBlock.GROWTH_STATE, FruitTreeLeavesBlock.TYPE.NORMAL)
                                .setValue(FruitTreeLeavesBlock.AGE, 0);
                        level.setBlock(pos, blockState, Block.UPDATE_ALL);
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return InteractionResult.SUCCESS;
    }
}
