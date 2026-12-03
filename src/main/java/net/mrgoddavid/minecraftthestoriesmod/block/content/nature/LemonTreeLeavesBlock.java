package net.mrgoddavid.minecraftthestoriesmod.block.content.nature;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.client.EntityUtils;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/25/2026
 */
@SuppressWarnings("NullableProblems")
public class LemonTreeLeavesBlock extends FruitTreeLeavesBlock implements BonemealableBlock {

    public static final MapCodec<LemonTreeLeavesBlock> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(ExtraCodecs.floatRange(0.0F, 1.0F)
                            .fieldOf("leaf_particle_chance")
                            .forGetter(leave -> leave.leafParticleChance), propertiesCodec())
                    .apply(instance, LemonTreeLeavesBlock::new));

    public static final String NAME = "lemon_tree";

    public LemonTreeLeavesBlock(float leafParticleChance, Properties properties) {
        super(leafParticleChance, MtsParticleTypes.LEMON_TREE_LEAF_PARTICLE, properties);
        this.registerDefaultState(this.defaultBlockState()
                .setValue(GROWTH_STATE, TYPE.NORMAL));
    }

    @Override
    public @NonNull BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
        return super.getStateForPlacement(context)
                .setValue(GROWTH_STATE, TYPE.NORMAL);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(GROWTH_STATE);
    }

    @Override
    public String getFruitTreeName() {
        return NAME;
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return level.getBlockState(pos.above()).isAir();
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        this.growFruitLeaves(level, pos, state);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!EntityUtils.isFruitTreesInHarshEnvironment(level, pos)) {
            if (this.checkSurroundingLightBrightness(level, pos)) {
                if (!this.isFullyGrown(state)) {
                    int a = surroundingHasGrownFlowersOrFruits(level, pos) ? 5 : 10;
                    if (random.nextInt(100 / a) == 0) {
                        int age = this.getAge(state);
                        level.setBlock(pos, this.getStateForAge(age + 1), 2);
                    }
                }
            }
        }
    }

    private static boolean surroundingHasGrownFlowersOrFruits(ServerLevel level, BlockPos pos) {
        return MathUtils.getSixDirections(pos)
                .stream()
                .filter(blockPos -> level.getBlockState(blockPos).hasProperty(GROWTH_STATE))
                .anyMatch(blockPos ->
                        level.getBlockState(blockPos).getValue(GROWTH_STATE) == TYPE.FLOWERING
                                || level.getBlockState(blockPos).getValue(GROWTH_STATE) == TYPE.MATURED);
    }

    @Override
    protected void growFruitLeaves(Level level, BlockPos pos, BlockState state) {
        int age = Math.min(MAX_AGE, this.getAge(state) + this.getBonemealAgeIncreases(level));
        TYPE growState;
        if (age >= 0 && age < 3) {
            growState =  TYPE.NORMAL;
        } else if (age >= 3 && age < 5) {
            growState =  TYPE.FLOWERING;
        } else {
            growState =  TYPE.MATURED;
        }
        BlockState newState = this.getStateForAge(age).setValue(GROWTH_STATE, growState);
        level.setBlock(pos, newState, 2);
    }
}
