package net.mrgoddavid.minecraftthestoriesmod.block;

import net.minecraft.client.Minecraft;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.mrgoddavid.minecraftthestoriesmod.block.content.DenseOaklinGrassBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.BlueberryBushBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.StrawberryCropBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.EnderExalterBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.EnricherBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.LemonTreeLeavesBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.OreCompressorBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.SqueezerBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.SuperCrafterBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.WoodlinPotBlock;
import net.mrgoddavid.minecraftthestoriesmod.fluid.MtsFluids;
import net.mrgoddavid.minecraftthestoriesmod.registries.MtsBlockSetTypes;
import net.mrgoddavid.minecraftthestoriesmod.registries.MtsWoodTypes;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.world.worldgen.tree.MtsTreeGrowers;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Holds all custom mod blocks.
 *
 * @author Mr. GodDavid
 * @since 8/13/2026
 */
@SuppressWarnings({"SpellCheckingInspection", "NullableProblems"})
public class MtsBlocks {

    public static final Block DEEPSLATE_AMETHYST_ORE = registerBlock("deepslate_amethyst_ore", properties -> new DropExperienceBlock(UniformInt.of(5, 7), properties),
            BlockBehaviour.Properties.of()
                    .strength(6f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE));

    public static final Block DEEPSLATE_RUBY_ORE = registerBlock("deepslate_ruby_ore", properties -> new DropExperienceBlock(UniformInt.of(4, 6), properties),
            BlockBehaviour.Properties.of()
                    .strength(6f, 7f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE));

    public static final Block DEEPSLATE_TOPAZ_ORE = registerBlock("deepslate_topaz_ore", properties -> new DropExperienceBlock(UniformInt.of(3, 5), properties),
            BlockBehaviour.Properties.of()
                    .strength(6f, 7f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE));

    public static final Block STONE_AMETHYST_ORE = registerBlock("stone_amethyst_ore", properties -> new DropExperienceBlock(UniformInt.of(5, 7), properties),
            BlockBehaviour.Properties.of()
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE));

    public static final Block STONE_RUBY_ORE = registerBlock("stone_ruby_ore", properties -> new DropExperienceBlock(UniformInt.of(4, 6), properties),
            BlockBehaviour.Properties.of()
                    .strength(3.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE));

    public static final Block STONE_TOPAZ_ORE = registerBlock("stone_topaz_ore", properties -> new DropExperienceBlock(UniformInt.of(3, 5), properties),
            BlockBehaviour.Properties.of()
                    .strength(3.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE));

    public static final Block RAW_STRONG_AMETHYST_BLOCK = registerBlock("raw_strong_amethyst_block", properties -> new Block(properties
            .strength(5f, 5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.AMETHYST)));

    public static final Block RAW_STRONG_DIAMOND_BLOCK = registerBlock("raw_strong_diamond_block", properties -> new Block(properties
            .strength(5f, 5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block RAW_STRONG_EMERALD_BLOCK = registerBlock("raw_strong_emerald_block", properties -> new Block(properties
            .strength(5f, 5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block RAW_STRONG_RUBY_BLOCK = registerBlock("raw_strong_ruby_block", properties -> new Block(properties.
            strength(5f, 5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block RAW_STRONG_TOPAZ_BLOCK = registerBlock("raw_strong_topaz_block", properties -> new Block(properties.
            strength(5f, 5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block STRONG_AMETHYST_BLOCK = registerBlock("strong_amethyst_block", properties -> new Block(properties.
            strength(7.5f, 9.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.AMETHYST)));

    public static final Block STRONG_DIAMOND_BLOCK = registerBlock("strong_diamond_block", properties -> new Block(properties.
            strength(7.5f, 9.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block STRONG_EMERALD_BLOCK = registerBlock("strong_emerald_block", properties -> new Block(properties.
            strength(7.5f, 9.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block STRONG_RUBY_BLOCK = registerBlock("strong_ruby_block", properties -> new Block(properties.
            strength(7.5f, 9.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block STRONG_TOPAZ_BLOCK = registerBlock("strong_topaz_block", properties -> new Block(properties.
            strength(7.5f, 9.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block STRONG_IRON_BLOCK = registerBlock("strong_iron_block", properties -> new Block(properties.
            strength(7.5f, 9.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.IRON)));

    public static final Block STRONG_GOLD_BLOCK = registerBlock("strong_gold_block", properties -> new Block(properties.
            strength(7.5f, 9.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block NETHER_STRONG_RUBY_ORE = registerBlock("nether_ruby_ore", properties -> new DropExperienceBlock(UniformInt.of(3, 6), properties),
            BlockBehaviour.Properties.of()
                    .strength(3.2F, 3.2F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.NETHER_GOLD_ORE));

    public static final Block END_STRONG_AMETHYST_ORE = registerBlock("end_amethyst_ore", properties -> new DropExperienceBlock(UniformInt.of(6, 9), properties),
            BlockBehaviour.Properties.of()
                    .strength(3.5F, 10.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE));

    public static final Block STRONG_AMETHYST_FENCE = registerBlock("strong_amethyst_fence", properties -> new FenceBlock(properties
            .strength(6.5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block STRONG_AMETHYST_FENCE_GATE = registerBlock("strong_amethyst_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA, properties
            .strength(6.5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block STRONG_AMETHYST_WALL = registerBlock("strong_amethyst_wall", properties -> new WallBlock(properties
            .strength(7.5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)));

    public static final Block RAW_STRONG_AMETHYST_WALL = registerBlock("raw_strong_amethyst_wall", properties -> new WallBlock(properties
            .strength(7.5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)));

    public static final Block SUPER_CRAFTER_BLOCK = registerBlock("super_crafter_default", properties -> new SuperCrafterBlock(properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)));

    public static final Block ENRICHER = registerBlock("enricher_default", properties -> new EnricherBlock(properties
            .strength(6.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .lightLevel(state -> state.getValue(EnricherBlock.LIT) ? 15 : 0)));

    public static final Block ENDER_EXALTER = registerBlock("ender_exalter", properties -> new EnderExalterBlock(properties
            .strength(4.5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)));

    public static final Block ORE_COMPRESSOR = registerBlock("ore_compressor_default", properties -> new OreCompressorBlock(properties
            .strength(6.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)));

    public static final Block SQUEEZER = registerBlock("squeezer_default", properties -> new SqueezerBlock(properties
            .strength(3.0f, 2.0f)
            .requiresCorrectToolForDrops()
            .ignitedByLava()
            .sound(SoundType.WOOD)));

    public static final Block WOODLIN_POT = registerBlock("woodlin_pot_default", properties -> new WoodlinPotBlock(properties
            .strength(1.0F, 1.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DECORATED_POT)));

    // #################################################################################################################
    // #                                              MTS CUSTOM FLUID                                                 #
    // #################################################################################################################
    public static final Block ENRICHER_WASTE_FLUID = registerBlock("enricher_waste_fluid", properties -> new LiquidBlock(MtsFluids.ENRICHER_WASTE_STILL, properties
            .replaceable()
            .noCollision()
            .noOcclusion()
            .liquid()));

    public static final Block BLUE_FUEL_FLUID = registerBlock("blue_fuel_fluid", properties -> new LiquidBlock(MtsFluids.BLUE_FUEL_STILL, properties
            .replaceable()
            .noCollision()
            .noOcclusion()
            .liquid()));

    // #################################################################################################################
    // #                                              MTS CUSTOM CROP                                                  #
    // #################################################################################################################
    public static final Block STRAWBERRY_CROP = registerBlockWithoutBlockItem("strawberry_crop", properties -> new StrawberryCropBlock(properties
            .noCollision()
            .randomTicks()
            .instabreak()
            .sound(SoundType.CROP)
            .pushReaction(PushReaction.DESTROY)));

    public static final Block BLUEBERRY_BUSH = registerBlockWithoutBlockItem("blueberry_bush", properties -> new BlueberryBushBlock(properties
            .randomTicks()
            .noCollision()
            .sound(SoundType.SWEET_BERRY_BUSH)
            .pushReaction(PushReaction.DESTROY)));

    // #################################################################################################################
    // #                                        MTS CUSTOM NATURAL BLOCKS                                              #
    // #################################################################################################################
    public static final Block COMPRESSED_WOOD = registerBlock("compressed_wood", properties -> new RotatedPillarBlock(properties
            .strength(3.5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block COMPRESSED_WOOD_LOG = registerBlock("compressed_wood_log", properties -> new RotatedPillarBlock(properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block COMPRESSED_WOOD_PLANKS = registerBlock("compressed_wood_planks", properties -> new RotatedPillarBlock(properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block STRIPPED_COMPRESSED_WOOD = registerBlock("stripped_compressed_wood", properties -> new RotatedPillarBlock(properties
            .strength(3.5f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block STRIPPED_COMPRESSED_WOOD_LOG = registerBlock("stripped_compressed_wood_log", properties -> new RotatedPillarBlock(properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block COMPRESSED_WOOD_FENCE = registerBlock("compressed_wood_fence", properties -> new FenceBlock(properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block COMPRESSED_WOOD_FENCE_GATE = registerBlock("compressed_wood_fence_gate", properties -> new FenceGateBlock(WoodType.ACACIA, properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block LEMON_TREE_LOG = registerBlock("lemon_tree_log", properties -> new RotatedPillarBlock(properties
            .strength(2.0F)
            .instrument(NoteBlockInstrument.BASS)
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block LEMON_TREE_WOOD = registerBlock("lemon_tree_wood", properties -> new RotatedPillarBlock(properties
            .strength(2.0F)
            .instrument(NoteBlockInstrument.BASS)
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block STRIPPED_LEMON_TREE_LOG = registerBlock("stripped_lemon_tree_log", properties -> new RotatedPillarBlock(properties
            .strength(2.0F)
            .instrument(NoteBlockInstrument.BASS)
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block STRIPPED_LEMON_TREE_WOOD = registerBlock("stripped_lemon_tree_wood", properties -> new RotatedPillarBlock(properties
            .strength(2.0F)
            .instrument(NoteBlockInstrument.BASS)
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block LEMON_TREE_LEAVES = registerBlock("lemon_tree_leaves", properties -> new LemonTreeLeavesBlock(0.01F, properties
            .strength(0.2F)
            .randomTicks()
            .sound(SoundType.WET_GRASS)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY)
            .isSuffocating(Blocks::never)
            .isRedstoneConductor(Blocks::never)
            .isViewBlocking(Blocks::never)));

    public static final Block FLOWERING_LEMON_TREE_LEAVES = registerBlock("flowering_lemon_tree_leaves", properties -> new LemonTreeLeavesBlock(0.01F, properties
            .strength(0.2F)
            .randomTicks()
            .sound(SoundType.WET_GRASS)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY)
            .isSuffocating(Blocks::never)
            .isRedstoneConductor(Blocks::never)
            .isViewBlocking(Blocks::never)));

    public static final Block MATURED_LEMON_TREE_LEAVES = registerBlock("matured_lemon_tree_leaves", properties -> new LemonTreeLeavesBlock(0.01F, properties
            .strength(0.2F)
            .randomTicks()
            .sound(SoundType.WET_GRASS)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY)
            .isSuffocating(Blocks::never)
            .isRedstoneConductor(Blocks::never)
            .isViewBlocking(Blocks::never)));

    public static final Block LEMON_TREE_PLANKS = registerBlock("lemon_tree_planks", properties -> new RotatedPillarBlock(properties
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
            .mapColor(MapColor.COLOR_YELLOW)));

    public static final Block LEMON_TREE_SAPLING = registerBlock("lemon_tree_sapling", properties -> new SaplingBlock(MtsTreeGrowers.LEMON_TREE, properties
            .mapColor(MapColor.PLANT)
            .noCollision()
            .randomTicks()
            .instabreak()
            .sound(SoundType.GRASS)
            .pushReaction(PushReaction.DESTROY)));

    public static final Block POTTED_LEMON_TREE_SAPLING = registerBlock("potted_lemon-tree_sapling", properties -> new FlowerPotBlock(LEMON_TREE_SAPLING, properties
            .instabreak()
            .noCollision()
            .pushReaction(PushReaction.DESTROY)));

    public static final Block ANCIENT_OAK_WOOD = registerBlock("ancient_oak_wood", properties -> new RotatedPillarBlock(properties
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .ignitedByLava()
            .mapColor(MapColor.COLOR_YELLOW)));

    public static final Block ANCIENT_OAK_LOG = registerBlock("ancient_oak_log", properties -> new RotatedPillarBlock(properties
            .sound(SoundType.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .ignitedByLava()
            .mapColor(MapColor.COLOR_YELLOW)));

    public static final Block STRIPPED_ANCIENT_OAK_WOOD = registerBlock("stripped_ancient_oak_wood", properties -> new RotatedPillarBlock(properties
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
            .instrument(NoteBlockInstrument.BASS)));

    public static final Block STRIPPED_ANCIENT_OAK_LOG = registerBlock("stripped_ancient_oak_log", properties -> new RotatedPillarBlock(properties
            .strength(2.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
            .instrument(NoteBlockInstrument.BASS)));

    public static final Block ANCIENT_OAK_LEAVES = registerBlock("ancient_oak_leaves", properties -> new TintedParticleLeavesBlock(0.01F, properties
            .mapColor(MapColor.PLANT)
            .strength(0.2F)
            .randomTicks()
            .sound(SoundType.GRASS)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.DESTROY)
            .isSuffocating(Blocks::never)
            .isRedstoneConductor(Blocks::never)
            .isViewBlocking(Blocks::never)));

    public static final Block ANCIENT_OAK_SAPLING = registerBlock("ancient_oak_sapling", properties -> new SaplingBlock(MtsTreeGrowers.ANCIENT_OAK_TREE, properties
            .mapColor(MapColor.PLANT)
            .noCollision()
            .randomTicks()
            .instabreak()
            .sound(SoundType.GRASS)
            .pushReaction(PushReaction.DESTROY)));

    public static final Block POTTED_ANCIENT_OAK_SAPLING = registerBlock("potted_ancient_oak_sapling", properties -> new FlowerPotBlock(ANCIENT_OAK_SAPLING, properties
            .instabreak()
            .noCollision()
            .pushReaction(PushReaction.DESTROY)));

    public static final Block ANCIENT_OAK_PLANKS = registerBlock("ancient_oak_planks", properties -> new RotatedPillarBlock(properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block ANCIENT_OAK_FENCE = registerBlock("ancient_oak_fence", properties -> new FenceBlock(properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block ANCIENT_OAK_FENCE_GATE = registerBlock("ancient_oak_fence_gate", properties -> new FenceGateBlock(WoodType.OAK, properties
            .strength(3.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block ANCIENT_OAK_SIGN = registerBlockWithoutBlockItem("ancient_oak_sign", properties -> new StandingSignBlock(MtsWoodTypes.ANCIENT_OAK, properties
            .mapColor(MapColor.PLANT)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .noCollision()
            .strength(1.0F)
            .ignitedByLava()));

    public static final Block ANCIENT_OAK_WALL_SIGN = registerBlockWithoutBlockItem("ancient_oak_wall_sign", properties -> new WallSignBlock(MtsWoodTypes.ANCIENT_OAK, properties),
            wallVariant(ANCIENT_OAK_SIGN, true)
                    .mapColor(MapColor.WOOD)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0F)
                    .ignitedByLava());

    public static final Block ANCIENT_OAK_SHELF = registerBlockWithoutBlockItem("ancient_oak_shelf", properties -> new ShelfBlock(properties
            .mapColor(ANCIENT_OAK_PLANKS.defaultMapColor())
            .instrument(NoteBlockInstrument.BASS)
            .sound(SoundType.SHELF)
            .ignitedByLava()
            .strength(2.0F, 3.0F)));

    public static final Block ANCIENT_OAK_STAIRS = registerLegacyStair("ancient_oak_stairs", MtsBlocks.ANCIENT_OAK_PLANKS);

    public static final Block ANCIENT_OAK_BUTTON = registerBlock("ancient_oak_button", properties -> new ButtonBlock(MtsBlockSetTypes.ANCIENT_OAK, 30, properties), Blocks.buttonProperties());

    public static final Block ANCIENT_OAK_SLAB = registerBlock("ancient_oak_slab", properties -> new SlabBlock(properties
            .mapColor(ANCIENT_OAK_PLANKS.defaultMapColor())
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0F, 3.0F)
            .sound(SoundType.WOOD)
            .ignitedByLava()));

    public static final Block DENSE_OAKLIN_GRASS_BLOCK = registerBlock("dense_oaklin_grass_block", properties -> new DenseOaklinGrassBlock(properties
            .mapColor(MapColor.GRASS)
            .strength(0.6F)
            .randomTicks()
            .sound(SoundType.GRASS)));

    public static final Block DENSE_OAKLIN_DIRT = registerBlock("dense_oaklin_dirt", properties -> new Block(properties
            .mapColor(MapColor.DIRT)
            .strength(0.5F)
            .sound(SoundType.GRAVEL)));

    public static final Block DENSE_OAKLIN_MYCELIUM = registerBlock("dense_oaklin_mycelium", properties -> new MyceliumBlock(properties
            .strength(0.6F)
            .randomTicks()
            .sound(SoundType.GRASS)
            .mapColor(MapColor.COLOR_PURPLE)));

    /**
     * Gets the resource key of the mod block.
     *
     * @param block mod block.
     * @return the resource key of the mod block.
     */

    public static ResourceKey<Block> getResourceKey(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    public static BlockBehaviour.Properties wallVariant(Block standingBlock, boolean copyName) {
        BlockBehaviour.Properties wallProperties = BlockBehaviour.Properties.of().overrideLootTable(standingBlock.getLootTable());
        if (copyName) {
            wallProperties = wallProperties.overrideDescription(standingBlock.getDescriptionId());
        }
        return wallProperties;
    }

    private static Block registerLegacyStair(String name, Block woodMaterial) {
        return registerBlock(name, properties -> new StairBlock(woodMaterial.defaultBlockState(), properties), BlockBehaviour.Properties.ofLegacyCopy(woodMaterial));
    }

    /**
     * Registers the block (3d object/model) into vanilla Minecraft. This method first create the {@link Identifier} by
     * utilizing the id of this mod and the name of the block. We have seen many usages. Then, we create a resource
     * key,  with the type parameter of {@link Block}, by calling the
     * {@link ResourceKey#create(ResourceKey, Identifier)}  method. {@link ResourceKey#create(ResourceKey, Identifier)}
     * has two parameters. The first one is the built-in registries called {@link Registries#BLOCK}, and the second one
     * is the identifier, which is the same we created in the first step. Next, we create an instance of {@link Block}.
     * We first use the {@link Function} API to apply the property of the {@link BlockBehaviour} to the block. We then
     * call the {@link MtsBlocks#registerModBlockItem(String, Block)} method to finish the block-item registration.
     * Finally, we return the registered block by calling {@link Registry#register(Registry, Identifier, Object)}, which
     * we have seen in {@link MtsBlocks#registerModBlockItem(String, Block)} method. The only difference is we pass
     * {@code BuiltInRegistries.BLOCK} as the register of block registration.
     *
     * @param name     of the block.
     * @param function from functional API in Java. Makes code more readable.
     * @return the registered block, after finished registered the block item.
     */
    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Identifier blockId = Constants.modId(name);
        ResourceKey<Block> blockResourceKey = ResourceKey.create(Registries.BLOCK, blockId);
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(blockResourceKey));
        registerModBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, blockId, toRegister);
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        return registerBlockWithoutBlockItem(name, function, BlockBehaviour.Properties.of());
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties properties) {
        Identifier blockId = Constants.modId(name);
        ResourceKey<Block> blockResourceKey = ResourceKey.create(Registries.BLOCK, blockId);
        Block toRegister = function.apply(properties.setId(blockResourceKey));
        return Registry.register(BuiltInRegistries.BLOCK, blockId, toRegister);
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties properties) {
        Identifier blockId = Constants.modId(name);
        ResourceKey<Block> blockResourceKey = ResourceKey.create(Registries.BLOCK, blockId);
        Block toRegister = function.apply(properties.setId(blockResourceKey));
        registerModBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, blockId, toRegister);
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, Component... tooltips) {
        Identifier blockId = Constants.modId(name);
        ResourceKey<Block> blockResourceKey = ResourceKey.create(Registries.BLOCK, blockId);
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(blockResourceKey));
        registerModBlockItem(name, toRegister, tooltips);
        return Registry.register(BuiltInRegistries.BLOCK, blockId, toRegister);
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, NonNullList<Function<Boolean, Component[]>> conditionTooltipNonnullList) {
        Identifier blockId = Constants.modId(name);
        ResourceKey<Block> blockResourceKey = ResourceKey.create(Registries.BLOCK, blockId);
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(blockResourceKey));
        registerModBlockItem(name, toRegister, conditionTooltipNonnullList);
        return Registry.register(BuiltInRegistries.BLOCK, blockId, toRegister);
    }

    /**
     * Registers the mod block item into vanilla Minecraft. This method first creates an {@link Identifier} by calling
     * the {@link Identifier#fromNamespaceAndPath(String, String)}, which combines the mod id and the name of the block
     * that is registered. We then call the {@link Registry#register(Registry, Identifier, Object)}. The type parameter
     * of the {@link Registry} is {@link Item}, and the type parameter of the value is the subclass of the type
     * parameter of the registry. In this case, the type parameter of the value is {@link BlockItem}, which is a
     * subclass of {@link Item}. For the {@link BlockItem}, we call the constructor by sending the block that we want
     * to register and the property of the block. The property of the block is initialized by calling the
     * {@link Item.Properties#useBlockDescriptionPrefix()}, which set the initial "block", and then the set the id by
     * using a resource key which is similar to when we register mod items. The prefix of the block will be used when
     * reading JSON files of block's model and texture files.
     *
     * @param name  of the mod block item, which is the same as the block's name.
     * @param block the instance of mod block.
     */
    private static void registerModBlockItem(String name, Block block) {
        Identifier id = Constants.modId(name);
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(ResourceKey.create(Registries.ITEM, id))));
    }

    private static void registerModBlockItem(String name, Block block, Component... tooltips) {
        Identifier id = Constants.modId(name);
        Registry.register(BuiltInRegistries.ITEM, id,
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(ResourceKey.create(Registries.ITEM, id))) {
                    @Override
                    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                        for (Component tooltip : tooltips) {
                            builder.accept(tooltip);
                        }
                        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                    }
                }
        );
    }

    private static void registerModBlockItem(String name, Block block, NonNullList<Function<Boolean, Component[]>> conditionTooltipNonnullList) {
        Identifier id = Constants.modId(name);
        Registry.register(BuiltInRegistries.ITEM, id,
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(ResourceKey.create(Registries.ITEM, id))) {
                    @Override
                    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                        for (Function<Boolean, Component[]> tooltipConditions : conditionTooltipNonnullList) {
                            for (Component tooltip : tooltipConditions.apply(Minecraft.getInstance().hasShiftDown())) {
                                builder.accept(tooltip);
                            }
                        }
                        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                    }
                }
        );
    }

    /**
     * The initializer method of this class.
     */
    public static void register() {
        MtsLogger.info("MTS Blocks");
    }

    /**
     * Private constructor.
     */
    private MtsBlocks() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
