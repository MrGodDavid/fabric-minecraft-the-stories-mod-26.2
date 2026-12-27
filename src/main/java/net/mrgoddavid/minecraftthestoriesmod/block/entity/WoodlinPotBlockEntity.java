package net.mrgoddavid.minecraftthestoriesmod.block.entity;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.mrgoddavid.minecraftthestoriesmod.block.abstraction.MtsAbstractBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.block.content.WoodlinPotBlock;
import net.mrgoddavid.minecraftthestoriesmod.component.MtsDataComponentTypes;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.AbstractWoodlinEntity;
import net.mrgoddavid.minecraftthestoriesmod.registries.MtsBlockEntities;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Mr. GodDavid
 * @since 11/8/2026
 */
public class WoodlinPotBlockEntity extends MtsAbstractBlockEntity {

    private static final Logger LOGGER = LogUtils.getLogger();
    public static final int MAX_WOODLINS = 3;
    public static final String WOODLINS_KEY = "woodlins";
    private final List<WoodlinPotBlockEntity.Occupant> occupants = new ArrayList<>(MAX_WOODLINS);

    public WoodlinPotBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(MtsBlockEntities.WOODLIN_POT_BE, worldPosition, blockState);
    }

    /**
     * Defines inventory drop logics here.
     */
    @Override
    public void drops() {
    }

    public int getOccupantCount() {
        return occupants.size();
    }

    public boolean isEmpty() {
        return occupants.isEmpty();
    }

    public boolean isFull() {
        return occupants.size() == MAX_WOODLINS;
    }

    public WoodlinPotBlockEntity.Occupant getOccupant(int slot) {
        return occupants.get(slot);
    }

    public List<WoodlinPotBlockEntity.Occupant> getOccupants() {
        return List.copyOf(occupants);
    }

    public boolean capture(AbstractWoodlinEntity woodlinEntity) {
        if (level == null || level.isClientSide() || this.isFull() || !woodlinEntity.isAlive() || woodlinEntity.isRemoved())
            return false;
        WoodlinPotBlockEntity.Occupant snapshot = WoodlinPotBlockEntity.Occupant.of(woodlinEntity);
        this.occupants.add(snapshot);
        woodlinEntity.stopRiding();
        woodlinEntity.ejectPassengers();
        woodlinEntity.discard();
        this.updatePot();
        return true;
    }

    public boolean releaseFirst() {
        if (level == null || level.isClientSide() || this.isEmpty())
            return false;
        WoodlinPotBlockEntity.Occupant occupant = this.occupants.getFirst();
        AbstractWoodlinEntity woodlinEntity = occupant.createEntity(level, this.worldPosition);
        if (woodlinEntity == null) return false;
        if (!this.positionWoodlin(woodlinEntity)) return false;
        if (!level.addFreshEntity(woodlinEntity)) return false;
        this.occupants.removeFirst();
        this.updatePot();
        return true;
    }

    private boolean positionWoodlin(AbstractWoodlinEntity woodlinEntity) {
        BlockPos.MutableBlockPos candidate = new BlockPos.MutableBlockPos();
        for (int i = 0; i < 5; i++) {
            candidate.set(this.worldPosition);
            switch (i) {
                case 0 -> candidate.move(1, 0, 0);
                case 1 -> candidate.move(-1, 0, 0);
                case 2 -> candidate.move(0, 0, 1);
                case 3 -> candidate.move(0, 0, -1);
                default -> candidate.move(0, 1, 0);
            }
            if (!level.getBlockState(candidate).isAir() || !level.getBlockState(candidate.above()).isAir())
                continue;
            woodlinEntity.setPos(candidate.getX() + 0.5, candidate.getY(), candidate.getZ() + 0.5);
            woodlinEntity.setYRot(level.getRandom().nextFloat() * 360.0F);
            woodlinEntity.setXRot(0.0F);
            if (level.noCollision(woodlinEntity, woodlinEntity.getBoundingBox())) return true;
        }
        return false;
    }

    private void updatePot() {
        BlockState oldBlockState = this.getBlockState();
        BlockState newBlockState = oldBlockState.setValue(WoodlinPotBlock.FULLNESS, this.getOccupantCount());
        level.setBlock(this.worldPosition, newBlockState, 3);
        this.setChanged();
        level.sendBlockUpdated(this.worldPosition, oldBlockState, newBlockState, 3);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store(WOODLINS_KEY, WoodlinPotBlockEntity.Occupant.LIST_CODEC, this.occupants);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.occupants.clear();
        input.read(WOODLINS_KEY, WoodlinPotBlockEntity.Occupant.LIST_CODEC)
                .ifPresent(saved -> this.occupants.addAll(saved.subList(0, Math.min(saved.size(), MAX_WOODLINS))));
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        if (!this.isEmpty()) {
            components.set(MtsDataComponentTypes.WOODLIN_POT_CONTENTS, new WoodlinPotContents(this.occupants));
        }
    }

    public void clearOccupants() {
        if (level == null || level.isClientSide()) return;
        this.occupants.clear();
        this.updatePot();
    }

    /**
     * @author Mr. GodDavid
     * @since 12/19/2026
     */
    private static class WoodlinData {

        private final WoodlinPotBlockEntity.Occupant occupant;

        private WoodlinData(final WoodlinPotBlockEntity.Occupant occupant) {
            this.occupant = occupant;
        }

        public WoodlinPotBlockEntity.Occupant toCcupant() {
            return new WoodlinPotBlockEntity.Occupant(this.occupant.entityData);
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 12/19/2026
     */
    public record Occupant(TypedEntityData<EntityType<?>> entityData) {

        public static final Codec<WoodlinPotBlockEntity.Occupant> CODEC = RecordCodecBuilder.create(
                instance -> instance.group(
                        TypedEntityData.codec(EntityType.CODEC).fieldOf("entity_data").forGetter(WoodlinPotBlockEntity.Occupant::entityData)
                ).apply(instance, WoodlinPotBlockEntity.Occupant::new));
        public static final Codec<List<WoodlinPotBlockEntity.Occupant>> LIST_CODEC = CODEC.listOf();
        public static final StreamCodec<RegistryFriendlyByteBuf, WoodlinPotBlockEntity.Occupant> STREAM_CODEC = StreamCodec.composite(
                TypedEntityData.streamCodec(EntityType.STREAM_CODEC), WoodlinPotBlockEntity.Occupant::entityData,
                WoodlinPotBlockEntity.Occupant::new);

        public static WoodlinPotBlockEntity.Occupant of(final Entity entity) {
            try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(entity.problemPath(), WoodlinPotBlockEntity.LOGGER)) {
                TagValueOutput output = TagValueOutput.createWithContext(reporter, entity.registryAccess());
                entity.save(output);
                return new WoodlinPotBlockEntity.Occupant(TypedEntityData.of(entity.getType(), output.buildResult()));
            }
        }

        public @Nullable AbstractWoodlinEntity createEntity(final Level level, final BlockPos potPos) {
            CompoundTag tag = this.entityData.copyTagWithoutId();
            Entity entity = EntityType.loadEntityRecursive(
                    this.entityData.type(),
                    tag,
                    level,
                    EntitySpawnReason.LOAD,
                    EntityProcessor.NOP
            );
            if (entity instanceof AbstractWoodlinEntity woodlinEntity) return woodlinEntity;
            return null;
        }

        public EntityType<?> entityType() {
            return this.entityData.type();
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 12/19/2026
     */
    public record WoodlinPotContents(List<WoodlinPotBlockEntity.Occupant> occupants) {

        public static final WoodlinPotContents EMPTY = new WoodlinPotContents(List.of());
        public static final Codec<WoodlinPotContents> CODEC = WoodlinPotBlockEntity.Occupant.CODEC.listOf()
                .xmap(WoodlinPotContents::new, WoodlinPotContents::occupants);
        public static final StreamCodec<RegistryFriendlyByteBuf, WoodlinPotBlockEntity.WoodlinPotContents> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.collection(ArrayList::new, WoodlinPotBlockEntity.Occupant.STREAM_CODEC),
                WoodlinPotContents::occupants,
                WoodlinPotContents::new);

        public WoodlinPotContents {
            occupants = List.copyOf(occupants);
            if (occupants.size() > 3) {
                ErrorMessageBuilder.infoAndThrow(this.getClass(), "A Woodlin Pot cannot contain more than 3 Woodlins");
            }
        }
    }
}
