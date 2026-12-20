package net.mrgoddavid.minecraftthestoriesmod.block.content.woodlin_pot;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.mrgoddavid.minecraftthestoriesmod.block.MtsBlockProperties;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.AbstractWoodlinEntity;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.client.EntityUtils;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * @author Mr. GodDavid
 * @since 11/8/2026
 */
@SuppressWarnings("NullableProblems")
public class WoodlinPotBlock extends BaseEntityBlock implements EntityBlock {

    public static final MapCodec<WoodlinPotBlock> CODEC = simpleCodec(WoodlinPotBlock::new);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final VoxelShape SHAPE = Block.box(0, 0.001, 0, 16, 26, 16);
    public static final String NAME = "woodlin_pot";
    public static final EnumProperty<TYPE> STATE = EnumProperty.create("type", TYPE.class);
    public static final IntegerProperty FULLNESS = MtsBlockProperties.WOODLIN_POT_FULLNESS;

    public WoodlinPotBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState()
                .setValue(FACING, Direction.NORTH)
                .setValue(STATE, TYPE.DEFAULT)
                .setValue(FULLNESS, 0));
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection())
                .setValue(STATE, TYPE.DEFAULT);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING, STATE, FULLNESS);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new WoodlinPotBlockEntity(worldPosition, blockState);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        if (!(level.getBlockEntity(pos) instanceof WoodlinPotBlockEntity potEntity)) return InteractionResult.PASS;
        if (player.isShiftKeyDown()) {
            return potEntity.releaseFirst() ? InteractionResult.SUCCESS : InteractionResult.PASS;
        }
        if (potEntity.isFull()) return InteractionResult.PASS;
        AbstractWoodlinEntity target = EntityUtils.getNearestLivingEntity((ServerLevel) level, new AABB(pos), AbstractWoodlinEntity.class, _ -> true, 3.0F,
                entity -> entity.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5)).orElse(null);
        return target != null && potEntity.capture(target) ? InteractionResult.SUCCESS : InteractionResult.PASS;
    }

    /**
     * @author Mr. GodDavid
     * @since 11/8/2026
     */
    public enum TYPE implements StringRepresentable {
        DEFAULT("default"),
        PLACEHOLDER("placeholder");

        private final String name;

        TYPE(String name) {
            this.name = name;
        }

        public String path() {
            return "block/" + NAME + "_" + this.name;
        }

        @Override
        public @NonNull String getSerializedName() {
            return this.name;
        }
    }
}
