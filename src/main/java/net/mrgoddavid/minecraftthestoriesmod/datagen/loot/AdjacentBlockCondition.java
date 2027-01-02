package net.mrgoddavid.minecraftthestoriesmod.datagen.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.mrgoddavid.minecraftthestoriesmod.MinecraftTheStoriesMod;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.NonNull;

import java.util.Set;

/**
 * Custom conditions for checking whether the offset block is the intended block.
 *
 * @param block intended block that the condition checking for.
 * @param x     offset x pos.
 * @param y     offset y pos.
 * @param z     offset z pos.
 * @author Mr. GodDavid
 * @since 1/1/2027
 */
public record AdjacentBlockCondition(Block block, int x, int y, int z) implements LootItemCondition {

    public static final MapCodec<AdjacentBlockCondition> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BuiltInRegistries.BLOCK.byNameCodec()
                    .fieldOf("block")
                    .forGetter(AdjacentBlockCondition::block),
            Codec.INT.fieldOf("x").forGetter(AdjacentBlockCondition::x),
            Codec.INT.fieldOf("y").forGetter(AdjacentBlockCondition::y),
            Codec.INT.fieldOf("z").forGetter(AdjacentBlockCondition::z)
    ).apply(instance, AdjacentBlockCondition::new));

    public static LootItemCondition.Builder matches(Block block, Direction direction) {
        return matches(block, direction.getStepX(), direction.getStepY(), direction.getStepZ());
    }

    public static LootItemCondition.Builder matches(Block block, int x, int y, int z) {
        return () -> new AdjacentBlockCondition(block, x, y, z);
    }

    @Override
    public @NonNull MapCodec<? extends LootItemCondition> codec() {
        return MAP_CODEC;
    }

    @Override
    public boolean test(LootContext lootContext) {
        ServerLevel level = lootContext.getLevel();

        BlockPos chestPos = BlockPos.containing(
                lootContext.getParameter(LootContextParams.ORIGIN)
        );

        BlockPos targetPos = chestPos.offset(x, y, z);

        boolean matches = level.getBlockState(targetPos).is(block);

        MinecraftTheStoriesMod.LOGGER.info(
                "AdjacentBlockCondition: chest={}, target={}, expected={}, actual={}, matches={}",
                chestPos,
                targetPos,
                block,
                level.getBlockState(targetPos).getBlock(),
                matches
        );

        return matches;
    }

    @Override
    public @NonNull @Unmodifiable Set<ContextKey<?>> getReferencedContextParams() {
        return Set.of(LootContextParams.ORIGIN);
    }
}
