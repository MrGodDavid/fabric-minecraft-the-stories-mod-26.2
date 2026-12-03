package net.mrgoddavid.minecraftthestoriesmod.item.content;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.mrgoddavid.minecraftthestoriesmod.block.content.nature.FruitTreeLeavesBlock;

/**
 * @author Mr. GodDavid
 * @since 12/2/2026
 */
public class FruitPickerItem extends Item {

    public FruitPickerItem(Properties properties) {
        super(properties);
    }

//    @Override
//    public InteractionResult useOn(UseOnContext context) {
//        Level level = context.getLevel();
//        BlockPos pos = context.getClickedPos();
//        BlockState blockState = level.getBlockState(pos);
//        Block block = blockState.getBlock();
//        if (!level.isClientSide()) {
//            if (block instanceof FruitTreeLeavesBlock fruitTreeLeavesBlock) {
//                FruitTreeLeavesBlock.TYPE growthStage = blockState.getValue(FruitTreeLeavesBlock.GROWTH_STATE);
//                System.out.println("Grow state: " + growthStage);
//                if (growthStage == FruitTreeLeavesBlock.TYPE.MATURED) {
//                    Block.dropResources(blockState, level, pos);
//                    level.setBlock(pos, blockState.setValue(FruitTreeLeavesBlock.GROWTH_STATE, FruitTreeLeavesBlock.TYPE.NORMAL), Block.UPDATE_ALL);
//                }
//            }
//        }
//        return InteractionResult.SUCCESS;
//    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();

        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        BlockState blockState = level.getBlockState(pos);

        if (!(blockState.getBlock() instanceof FruitTreeLeavesBlock)) {
            return InteractionResult.PASS;
        }

        FruitTreeLeavesBlock.TYPE growthStage =
                blockState.getValue(FruitTreeLeavesBlock.GROWTH_STATE);

        System.out.println("Growth stage: " + growthStage);
        System.out.println("Is matured: " +
                (growthStage == FruitTreeLeavesBlock.TYPE.MATURED));

        if (growthStage != FruitTreeLeavesBlock.TYPE.MATURED) {
            return InteractionResult.SUCCESS;
        }

        if (level instanceof net.minecraft.server.level.ServerLevel serverLevel) {

            var drops = Block.getDrops(
                    blockState,
                    serverLevel,
                    pos,
                    null,
                    context.getPlayer(),
                    context.getItemInHand()
            );

            System.out.println("Generated drops: " + drops);

            for (var drop : drops) {
                System.out.println("Drop: " + drop);
                Block.popResource(level, pos, drop);
            }

            level.setBlock(
                    pos,
                    blockState.setValue(
                            FruitTreeLeavesBlock.GROWTH_STATE,
                            FruitTreeLeavesBlock.TYPE.NORMAL
                    ),
                    Block.UPDATE_ALL
            );
        }

        return InteractionResult.SUCCESS;
    }
}
