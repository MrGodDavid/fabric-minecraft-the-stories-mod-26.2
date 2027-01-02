package net.mrgoddavid.minecraftthestoriesmod.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

/**
 * @author Mr. GodDavid
 * @since 1/1/2027
 */
public class MtsLootTableProvider extends SimpleFabricLootTableSubProvider {

    public MtsLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture, LootContextParamSets.CHEST);
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
        output.accept(MtsLootTables.ABANDONED_HAY_WAGON,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .setRolls(UniformGenerator.between(5.0F, 10.0F))
                                .setBonusRolls(ConstantValue.exactly(1.0F))
                                .add(LootItem.lootTableItem(Items.WHEAT).setWeight(7))
                                .add(LootItem.lootTableItem(Items.WHEAT_SEEDS).setWeight(2))
                                .add(LootItem.lootTableItem(Items.SUGAR).setWeight(1))
                                .when(AdjacentBlockCondition.matches(Blocks.DARK_OAK_TRAPDOOR, Direction.DOWN)))
        );
    }
}
