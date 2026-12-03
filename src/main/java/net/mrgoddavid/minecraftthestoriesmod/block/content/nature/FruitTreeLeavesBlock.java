package net.mrgoddavid.minecraftthestoriesmod.block.content.nature;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 12/1/2026
 */
public abstract class FruitTreeLeavesBlock extends UntintedParticleLeavesBlock implements BonemealableBlock {

    /**
     * @author Mr. GodDavid
     * @since 11/25/2026 - original created in LemonTreeLeavesBlock class
     * @since 12/1/2026 - abstracted this class to FruitTreeLeavesBlock class
     */
    public enum TYPE implements StringRepresentable {
        // don't judge these...
        NORMAL("_leaves"),
        FLOWERING("flowering_"),
        MATURED("matured_");

        private final String name;

        TYPE(String name) {
            this.name = name;
        }

        public String path(String fruitTreeName) {
            return switch (this) {
                case NORMAL -> "block/" + fruitTreeName + this.name;
                case FLOWERING, MATURED -> "block/" + this.name + fruitTreeName + "_leaves";
            };
        }

        @Override
        public @NonNull String getSerializedName() {
            return this.name;
        }
    }

    public static final EnumProperty<TYPE> GROWTH_STATE = EnumProperty.create("lemon_leaf_growth_state", TYPE.class);
    public static final IntegerProperty AGE = BlockStateProperties.AGE_5;
    public static final int MAX_AGE = 5;

    public FruitTreeLeavesBlock(float leafParticleChance, ParticleOptions leafParticle, Properties properties) {
        super(leafParticleChance, leafParticle, properties);
        this.registerDefaultState(this.defaultBlockState()
                .setValue(AGE, 0));
    }

    @Override
    public @NonNull BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
        return this.defaultBlockState()
                .setValue(AGE, 0);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(AGE);
    }

    public abstract String getFruitTreeName();

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        this.growFruitLeaves(level, pos, state);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    protected final int getAge(BlockState state) {
        return state.getValue(AGE);
    }

    public BlockState getStateForAge(final int age) {
        return this.defaultBlockState().setValue(AGE, age);
    }

    protected abstract void growFruitLeaves(Level level, BlockPos pos, BlockState state);

    protected final int getBonemealAgeIncreases(final Level level) {
        return Mth.nextInt(level.getRandom(), 1, 2);
    }

    protected final boolean isFullyGrown(BlockState state) {
        return this.getAge(state) == MAX_AGE;
    }

    protected boolean checkSurroundingLightBrightness(ServerLevel level, BlockPos pos) {
        return this.checkOneSideBrightness(level, pos.above(), 9)
                && this.checkOneSideBrightness(level, pos.east(), 9)
                && this.checkOneSideBrightness(level, pos.west(), 9)
                && this.checkOneSideBrightness(level, pos.north(), 9)
                && this.checkOneSideBrightness(level, pos.south(), 9)
                && this.checkOneSideBrightness(level, pos.below(), 6);
    }

    private boolean checkOneSideBrightness(ServerLevel level, BlockPos pos, int minBrightness) {
        return level.getRawBrightness(pos, 0) >= minBrightness;
    }
}
