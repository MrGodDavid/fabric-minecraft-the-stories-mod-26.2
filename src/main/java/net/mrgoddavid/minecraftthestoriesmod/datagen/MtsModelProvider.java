package net.mrgoddavid.minecraftthestoriesmod.datagen;

import com.mojang.math.Quadrant;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.color.item.Constant;
import net.minecraft.client.color.item.GrassColorSource;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.numeric.UseDuration;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks;
import net.mrgoddavid.minecraftthestoriesmod.block.abstraction.FruitTreeLeavesBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.BlueberryBushBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.StrawberryCropBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.EnricherBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.LemonTreeLeavesBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.OreCompressorBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.SqueezerBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.SuperCrafterBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.content.WoodlinPotBlock;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsArmorMaterials;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItemModelTemplates;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItems;
import net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction.MtsBowItem;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import org.jspecify.annotations.NonNull;

import java.util.function.Function;

import static net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks.*;
import static net.mrgoddavid.minecraftthestoriesmod.item.MtsItems.*;

/**
 * Adapts the {@link FabricModelProvider} class. Generates the JSON files for mod items/blocks.
 *
 * @author Mr. GodDavid
 * @since 8/12/2026
 */
public class MtsModelProvider extends FabricModelProvider {

    public MtsModelProvider(FabricPackOutput output) {
        super(output);
        MtsLogger.info("Custom Block and Item Models");
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(DEEPSLATE_AMETHYST_ORE);
        blockModelGenerators.createTrivialCube(DEEPSLATE_RUBY_ORE);
        blockModelGenerators.createTrivialCube(DEEPSLATE_TOPAZ_ORE);
        blockModelGenerators.createTrivialCube(NETHER_STRONG_RUBY_ORE);
        blockModelGenerators.createTrivialCube(END_STRONG_AMETHYST_ORE);
        blockModelGenerators.family(RAW_STRONG_AMETHYST_BLOCK)
                .wall(RAW_STRONG_AMETHYST_WALL);
        blockModelGenerators.createTrivialCube(RAW_STRONG_DIAMOND_BLOCK);
        blockModelGenerators.createTrivialCube(RAW_STRONG_EMERALD_BLOCK);
        blockModelGenerators.createTrivialCube(RAW_STRONG_RUBY_BLOCK);
        blockModelGenerators.createTrivialCube(RAW_STRONG_TOPAZ_BLOCK);
        blockModelGenerators.createTrivialCube(STONE_AMETHYST_ORE);
        blockModelGenerators.createTrivialCube(STONE_RUBY_ORE);
        blockModelGenerators.createTrivialCube(STONE_TOPAZ_ORE);
        blockModelGenerators.family(STRONG_AMETHYST_BLOCK)
                .fence(STRONG_AMETHYST_FENCE)
                .fenceGate(STRONG_AMETHYST_FENCE_GATE)
                .wall(STRONG_AMETHYST_WALL);
        blockModelGenerators.createTrivialCube(STRONG_DIAMOND_BLOCK);
        blockModelGenerators.createTrivialCube(STRONG_EMERALD_BLOCK);
        blockModelGenerators.createTrivialCube(STRONG_RUBY_BLOCK);
        blockModelGenerators.createTrivialCube(STRONG_TOPAZ_BLOCK);
        blockModelGenerators.createTrivialCube(STRONG_IRON_BLOCK);
        blockModelGenerators.createTrivialCube(STRONG_GOLD_BLOCK);

        // #################################################################################################################
        // #                                        CUSTOM WOOD AND TOOLS                                                  #
        // #################################################################################################################
        // COMPRESSED WOOD
        blockModelGenerators.createAxisAlignedPillarBlock(COMPRESSED_WOOD, TexturedModel.CUBE);
        blockModelGenerators.createAxisAlignedPillarBlock(STRIPPED_COMPRESSED_WOOD, TexturedModel.CUBE);
        blockModelGenerators.woodProvider(COMPRESSED_WOOD_LOG).log(COMPRESSED_WOOD_LOG);
        blockModelGenerators.woodProvider(STRIPPED_COMPRESSED_WOOD_LOG).log(STRIPPED_COMPRESSED_WOOD_LOG);
        blockModelGenerators.family(COMPRESSED_WOOD_PLANKS)
                .fence(COMPRESSED_WOOD_FENCE)
                .fenceGate(COMPRESSED_WOOD_FENCE_GATE);
        // LEMON TREE
        blockModelGenerators.createAxisAlignedPillarBlock(LEMON_TREE_WOOD, TexturedModel.CUBE);
        blockModelGenerators.createAxisAlignedPillarBlock(STRIPPED_LEMON_TREE_WOOD, TexturedModel.CUBE);
        blockModelGenerators.woodProvider(LEMON_TREE_LOG).log(LEMON_TREE_LOG);
        blockModelGenerators.woodProvider(STRIPPED_LEMON_TREE_LOG).log(STRIPPED_LEMON_TREE_LOG);
        blockModelGenerators.family(LEMON_TREE_PLANKS);
        this.generateFruitTreeLeavesModels(LEMON_TREE_LEAVES, blockModelGenerators);
        blockModelGenerators.createPlantWithDefaultItem(LEMON_TREE_SAPLING, POTTED_LEMON_TREE_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);
        // ANCIENT OAK
        blockModelGenerators.createAxisAlignedPillarBlock(ANCIENT_OAK_WOOD, TexturedModel.CUBE);
        blockModelGenerators.createAxisAlignedPillarBlock(STRIPPED_ANCIENT_OAK_WOOD, TexturedModel.CUBE);
        blockModelGenerators.woodProvider(ANCIENT_OAK_LOG).log(ANCIENT_OAK_LOG);
        blockModelGenerators.woodProvider(STRIPPED_ANCIENT_OAK_LOG).log(STRIPPED_ANCIENT_OAK_LOG);
        blockModelGenerators.family(ANCIENT_OAK_PLANKS)
                .fence(ANCIENT_OAK_FENCE)
                .fenceGate(ANCIENT_OAK_FENCE_GATE)
                .slab(ANCIENT_OAK_SLAB)
                .stairs(ANCIENT_OAK_STAIRS)
                .button(ANCIENT_OAK_BUTTON);
        this.createStandingSign(blockModelGenerators, MtsBlocks.ANCIENT_OAK_SIGN, ANCIENT_OAK_PLANKS);
        this.createWallSign(blockModelGenerators, MtsBlocks.ANCIENT_OAK_WALL_SIGN, MtsBlocks.ANCIENT_OAK_SIGN, ANCIENT_OAK_PLANKS);
        blockModelGenerators.createShelf(MtsBlocks.ANCIENT_OAK_SHELF, STRIPPED_ANCIENT_OAK_LOG);
        blockModelGenerators.createTintedLeaves(ANCIENT_OAK_LEAVES, TexturedModel.LEAVES, 0x2D6464);
        blockModelGenerators.createPlantWithDefaultItem(ANCIENT_OAK_SAPLING, POTTED_ANCIENT_OAK_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);
        // DENSE OAKLIN GRASS BLOCKS
        blockModelGenerators.createTrivialCube(DENSE_OAKLIN_DIRT);
        this.createSnowyMyceliumVariation(blockModelGenerators, DENSE_OAKLIN_GRASS_BLOCK, DENSE_OAKLIN_MYCELIUM, DENSE_OAKLIN_DIRT);

        // #################################################################################################################
        // #                                        CUSTOM BLOCK MODELS                                                    #
        // #################################################################################################################
        this.generateFacingModels(blockModelGenerators, SUPER_CRAFTER_BLOCK, SuperCrafterBlock.STATE, SuperCrafterBlock.FACING, (type -> Constants.modId(type.path())));
        this.generateFacingModels(blockModelGenerators, ENRICHER, EnricherBlock.STATE, EnricherBlock.FACING, (type -> Constants.modId(type.path())));
        this.generateFacingModels(blockModelGenerators, ORE_COMPRESSOR, OreCompressorBlock.STATE, OreCompressorBlock.FACING, (type -> Constants.modId(type.path())));
        this.generateFacingModels(blockModelGenerators, SQUEEZER, SqueezerBlock.STATE, SqueezerBlock.FACING, (type -> Constants.modId(type.path())));
        this.generateFacingModels(blockModelGenerators, WOODLIN_POT, WoodlinPotBlock.STATE, WoodlinPotBlock.FACING, (type -> Constants.modId(type.path())));
        blockModelGenerators.createNonTemplateModelBlock(ENDER_EXALTER);

        blockModelGenerators.createCropBlock(STRAWBERRY_CROP, StrawberryCropBlock.AGE, 0, 1, 2, 3, 4, 5);
        blockModelGenerators.createCrossBlock(BLUEBERRY_BUSH, BlockModelGenerators.PlantType.NOT_TINTED, BlueberryBushBlock.AGE, 0, 1, 2, 3);
    }

    public void createStandingSign(BlockModelGenerators blockModelGenerators, Block sign, Block materialPlanks) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.ALL, TextureMapping.getBlockTexture(sign))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(materialPlanks));
        Identifier rot0 = ModelTemplates.SIGN_ROT_0.createWithSuffix(sign, "_rot_0", textures, blockModelGenerators.modelOutput);
        Identifier rot1 = ModelTemplates.SIGN_ROT_1.createWithSuffix(sign, "_rot_1", textures, blockModelGenerators.modelOutput);
        Identifier rot2 = ModelTemplates.SIGN_ROT_2.createWithSuffix(sign, "_rot_2", textures, blockModelGenerators.modelOutput);
        Identifier rot3 = ModelTemplates.SIGN_ROT_3.createWithSuffix(sign, "_rot_3", textures, blockModelGenerators.modelOutput);
        blockModelGenerators.blockStateOutput.accept(
                BlockModelGenerators.createSign(sign,
                        BlockModelGenerators.plainVariant(rot0),
                        BlockModelGenerators.plainVariant(rot1),
                        BlockModelGenerators.plainVariant(rot2),
                        BlockModelGenerators.plainVariant(rot3)
                ));
    }

    public void createWallSign(BlockModelGenerators blockModelGenerators, Block wallSign, Block sign, Block materialPlank) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.ALL, TextureMapping.getBlockTexture(sign))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(materialPlank));
        Identifier modelID = ModelTemplates.WALL_SIGN.create(wallSign, textures, blockModelGenerators.modelOutput);
        MultiVariant variant = BlockModelGenerators.plainVariant(modelID);
        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(wallSign)
                        .with(PropertyDispatch.initial(WallSignBlock.FACING)
                                .select(Direction.SOUTH, variant)
                                .select(Direction.WEST, variant.with(BlockModelGenerators.Y_ROT_90))
                                .select(Direction.NORTH, variant.with(BlockModelGenerators.Y_ROT_180))
                                .select(Direction.EAST, variant.with(BlockModelGenerators.Y_ROT_270))
                        )
        );
    }

    public void generateFruitTreeLeavesModels(Block leaves, BlockModelGenerators blockModelGenerators) {
        if (!(leaves instanceof FruitTreeLeavesBlock)) {
            MtsLogger.warn("Bad usage of generateFruitTreeLeavesModels() since the input block is not an instance " +
                    "of FruitTreeLeavesBlock class!");
            return;
        }

        if (leaves instanceof LemonTreeLeavesBlock lemonTreeLeaves) {
            Identifier normalModel = this.createFruitTreeLeavesModel(blockModelGenerators, lemonTreeLeaves, LemonTreeLeavesBlock.TYPE.NORMAL);
            Identifier floweringModel = this.createFruitTreeLeavesModel(blockModelGenerators, lemonTreeLeaves, LemonTreeLeavesBlock.TYPE.FLOWERING);
            Identifier maturedModel = this.createFruitTreeLeavesModel(blockModelGenerators, lemonTreeLeaves, LemonTreeLeavesBlock.TYPE.MATURED);
            blockModelGenerators.blockStateOutput.accept(
                    MultiVariantGenerator.dispatch(lemonTreeLeaves)
                            .with(PropertyDispatch.initial(LemonTreeLeavesBlock.AGE)
                                    .select(0, BlockModelGenerators.plainVariant(normalModel))
                                    .select(1, BlockModelGenerators.plainVariant(normalModel))
                                    .select(2, BlockModelGenerators.plainVariant(normalModel))
                                    .select(3, BlockModelGenerators.plainVariant(floweringModel))
                                    .select(4, BlockModelGenerators.plainVariant(floweringModel))
                                    .select(5, BlockModelGenerators.plainVariant(maturedModel))
                            )
            );
            blockModelGenerators.registerSimpleTintedItemModel(lemonTreeLeaves, normalModel, new Constant(0xFFFFFF));
        }
    }

    private <L extends FruitTreeLeavesBlock> Identifier createFruitTreeLeavesModel(BlockModelGenerators blockModelGenerators, L block, L.TYPE type) {
        String name = type.path(block.getFruitTreeName());
        Identifier modId = Constants.modId(name);
        TextureMapping textures = TextureMapping.singleSlot(TextureSlot.ALL, new Material(modId));
        return ModelTemplates.LEAVES.create(modId, textures, blockModelGenerators.modelOutput);
    }

    public void createSnowyMyceliumVariation(BlockModelGenerators blockModelGenerators, Block mtsGrassBlock, Block mtsMyceliumBlock, Block bottomTextureMappingBlock) {
        Material bottomTexture = TextureMapping.getBlockTexture(bottomTextureMappingBlock);
        // normal grass
        TextureMapping normalGrassMapping = new TextureMapping()
                .put(TextureSlot.BOTTOM, bottomTexture)
                .copyForced(TextureSlot.BOTTOM, TextureSlot.PARTICLE)
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(mtsGrassBlock, "_top"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(mtsGrassBlock, "_side"));
        Identifier normalGrassModel = ModelTemplates.CUBE_BOTTOM_TOP.create(mtsGrassBlock, normalGrassMapping, blockModelGenerators.modelOutput);
        MultiVariant normalMtsGrass = BlockModelGenerators.createRotatedVariants(BlockModelGenerators.plainModel(normalGrassModel));
        // snowy grass
        TextureMapping snowyMapping = new TextureMapping()
                .put(TextureSlot.BOTTOM, bottomTexture)
                .copyForced(TextureSlot.BOTTOM, TextureSlot.PARTICLE)
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(mtsGrassBlock, "_top"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(mtsGrassBlock, "_snow"));
        MultiVariant snowyGrass = BlockModelGenerators.plainVariant(ModelTemplates.CUBE_BOTTOM_TOP.createWithSuffix(mtsGrassBlock, "_snow", snowyMapping, blockModelGenerators.modelOutput));
        Identifier snowyMtsGrassBlockModel = ModelLocationUtils.getModelLocation(mtsGrassBlock);
        blockModelGenerators.createGrassLikeBlock(mtsGrassBlock, normalMtsGrass, snowyGrass);
        blockModelGenerators.registerSimpleTintedItemModel(mtsGrassBlock, snowyMtsGrassBlockModel, new GrassColorSource());
        // mycelium variant
        MultiVariant myceliumModel = BlockModelGenerators.createRotatedVariants(
                BlockModelGenerators.plainModel(
                        TexturedModel.CUBE_TOP_BOTTOM.get(mtsMyceliumBlock).updateTextures(m -> m.put(TextureSlot.BOTTOM, bottomTexture)).create(mtsMyceliumBlock, blockModelGenerators.modelOutput)
                )
        );
        blockModelGenerators.createGrassLikeBlock(mtsMyceliumBlock, myceliumModel, snowyGrass);
    }

    public <T extends Enum<T> & StringRepresentable> void generateFacingModels(
            BlockModelGenerators blockModelGenerators,
            Block block,
            EnumProperty<T> stateProperty,
            Property<Direction> facingProperty,
            Function<T, Identifier> modelProvider
    ) {
        PropertyDispatch.C2<MultiVariant, @NonNull T, Direction> dispatch = PropertyDispatch.initial(stateProperty, facingProperty);
        for (T state : stateProperty.getPossibleValues()) {
            Identifier modelId = modelProvider.apply(state);
            dispatch.select(state, Direction.NORTH, BlockModelGenerators.plainVariant(modelId));
            dispatch.select(state, Direction.EAST, BlockModelGenerators.plainVariant(modelId).with(VariantMutator.Y_ROT.withValue(Quadrant.R90)));
            dispatch.select(state, Direction.SOUTH, BlockModelGenerators.plainVariant(modelId).with(VariantMutator.Y_ROT.withValue(Quadrant.R180)));
            dispatch.select(state, Direction.WEST, BlockModelGenerators.plainVariant(modelId).with(VariantMutator.Y_ROT.withValue(Quadrant.R270)));
        }
        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(dispatch));
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        final ModelTemplate flatItemTemplate = ModelTemplates.FLAT_ITEM;
        final ModelTemplate flatHandledItemTemplate = ModelTemplates.FLAT_HANDHELD_ITEM;

        itemModelGenerators.generateFlatItem(STRONG_DIAMOND_PRESSED_PLATE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_IRON_PRESSED_PLATE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_IRON_ZEN_STAFF_STAGE_TWO, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_IRON_ZEN_STAFF_STAGE_THREE, flatItemTemplate);

        itemModelGenerators.generateFlatItem(BROKEN_IRON_PICKAXE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(BROKEN_DIAMOND_PICKAXE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(PUBLIC_ENEMY_EFFECT_ICON, flatItemTemplate);

        itemModelGenerators.generateFlatItem(RAW_STRONG_AMETHYST, flatItemTemplate);
        itemModelGenerators.generateFlatItem(RAW_STRONG_DIAMOND, flatItemTemplate);
        itemModelGenerators.generateFlatItem(RAW_STRONG_EMERALD, flatItemTemplate);
        itemModelGenerators.generateFlatItem(RAW_STRONG_RUBY, flatItemTemplate);
        itemModelGenerators.generateFlatItem(RAW_STRONG_TOPAZ, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_AMETHYST, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_AMETHYST_INGOT, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_DIAMOND, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_DIAMOND_INGOT, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_EMERALD, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_EMERALD_INGOT, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_GOLD, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_GOLD_INGOT, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_IRON, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_IRON_INGOT, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_RUBY, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_RUBY_INGOT, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_TOPAZ, flatItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_TOPAZ_INGOT, flatItemTemplate);

        itemModelGenerators.generateFlatItem(ENRICHER_WASTE_BUCKET, flatItemTemplate);
        itemModelGenerators.generateFlatItem(BLUE_FUEL_BUCKET, flatItemTemplate);

        itemModelGenerators.generateFlatItem(RARE_UPGRADE_SCROLL_STAGE_ONE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(RARE_UPGRADE_SCROLL_STAGE_TWO, flatItemTemplate);
        itemModelGenerators.generateFlatItem(RARE_UPGRADE_SCROLL_STAGE_THREE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(EPIC_UPGRADE_SCROLL_STAGE_ONE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(EPIC_UPGRADE_SCROLL_STAGE_TWO, flatItemTemplate);
        itemModelGenerators.generateFlatItem(EPIC_UPGRADE_SCROLL_STAGE_THREE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(EPIC_UPGRADE_SCROLL_STAGE_FOUR, flatItemTemplate);
        itemModelGenerators.generateFlatItem(LEGENDARY_UPGRADE_SCROLL_STAGE_ONE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(LEGENDARY_UPGRADE_SCROLL_STAGE_TWO, flatItemTemplate);
        itemModelGenerators.generateFlatItem(LEGENDARY_UPGRADE_SCROLL_STAGE_THREE, flatItemTemplate);
        itemModelGenerators.generateFlatItem(LEGENDARY_UPGRADE_SCROLL_STAGE_FOUR, flatItemTemplate);
        itemModelGenerators.generateFlatItem(LEGENDARY_UPGRADE_SCROLL_STAGE_FIVE, flatItemTemplate);

        itemModelGenerators.generateFlatItem(STRONG_AMETHYST_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_AMETHYST_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_AMETHYST_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_AMETHYST_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateSpear(STRONG_AMETHYST_SPEAR);
        itemModelGenerators.generateFlatItem(STRONG_AMETHYST_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(EMERALD_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(EMERALD_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(EMERALD_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(EMERALD_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateSpear(EMERALD_SPEAR);
        itemModelGenerators.generateFlatItem(EMERALD_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_RUBY_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_RUBY_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_RUBY_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_RUBY_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateSpear(STRONG_RUBY_SPEAR);
        itemModelGenerators.generateFlatItem(STRONG_RUBY_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_TOPAZ_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_TOPAZ_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_TOPAZ_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(STRONG_TOPAZ_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateSpear(STRONG_TOPAZ_SPEAR);
        itemModelGenerators.generateFlatItem(STRONG_TOPAZ_SWORD, flatHandledItemTemplate);

        itemModelGenerators.generateFlatItem(ACACIA_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(ACACIA_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(ACACIA_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(ACACIA_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(ACACIA_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(ACACIA_SPEAR, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(ACACIA_CUDGEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCH_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCH_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCH_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCH_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCH_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCH_SPEAR, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCH_CUDGEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRY_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRY_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRY_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRY_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRY_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRY_SPEAR, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRY_CUDGEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(DARK_OAK_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(DARK_OAK_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(DARK_OAK_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(DARK_OAK_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(DARK_OAK_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(DARK_OAK_SPEAR, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(DARK_OAK_CUDGEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(JUNGLE_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(JUNGLE_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(JUNGLE_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(JUNGLE_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(JUNGLE_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(JUNGLE_SPEAR, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(JUNGLE_CUDGEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROVE_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROVE_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROVE_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROVE_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROVE_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROVE_SPEAR, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROVE_CUDGEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(OAK_CUDGEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(PALE_OAK_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(PALE_OAK_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(PALE_OAK_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(PALE_OAK_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(PALE_OAK_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(PALE_OAK_SPEAR, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(PALE_OAK_CUDGEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCE_AXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCE_HOE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCE_PICKAXE, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCE_SHOVEL, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCE_SWORD, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCE_SPEAR, flatHandledItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCE_CUDGEL, flatHandledItemTemplate);

        itemModelGenerators.generateTrimmableItem(EMERALD_HELMET, MtsArmorMaterials.EMERALD_KEY, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModelGenerators.generateTrimmableItem(EMERALD_CHESTPLATE, MtsArmorMaterials.EMERALD_KEY, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModelGenerators.generateTrimmableItem(EMERALD_LEGGINGS, MtsArmorMaterials.EMERALD_KEY, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModelGenerators.generateTrimmableItem(EMERALD_BOOTS, MtsArmorMaterials.EMERALD_KEY, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModelGenerators.generateTrimmableItem(STRONG_TOPAZ_HELMET, MtsArmorMaterials.TOPAZ_KEY, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModelGenerators.generateTrimmableItem(STRONG_TOPAZ_CHESTPLATE, MtsArmorMaterials.TOPAZ_KEY, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModelGenerators.generateTrimmableItem(STRONG_TOPAZ_LEGGINGS, MtsArmorMaterials.TOPAZ_KEY, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModelGenerators.generateTrimmableItem(STRONG_TOPAZ_BOOTS, MtsArmorMaterials.TOPAZ_KEY, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModelGenerators.generateTrimmableItem(STRONG_RUBY_HELMET, MtsArmorMaterials.RUBY_KEY, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModelGenerators.generateTrimmableItem(STRONG_RUBY_CHESTPLATE, MtsArmorMaterials.RUBY_KEY, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModelGenerators.generateTrimmableItem(STRONG_RUBY_LEGGINGS, MtsArmorMaterials.RUBY_KEY, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModelGenerators.generateTrimmableItem(STRONG_RUBY_BOOTS, MtsArmorMaterials.RUBY_KEY, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModelGenerators.generateTrimmableItem(STRONG_AMETHYST_HELMET, MtsArmorMaterials.AMETHYST_KEY, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModelGenerators.generateTrimmableItem(STRONG_AMETHYST_CHESTPLATE, MtsArmorMaterials.AMETHYST_KEY, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModelGenerators.generateTrimmableItem(STRONG_AMETHYST_LEGGINGS, MtsArmorMaterials.AMETHYST_KEY, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModelGenerators.generateTrimmableItem(STRONG_AMETHYST_BOOTS, MtsArmorMaterials.AMETHYST_KEY, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);

        itemModelGenerators.declareCustomModelItem(HAMMER_OF_CRAFTER);
        itemModelGenerators.declareCustomModelItem(TEST_LONG_STICK);

        itemModelGenerators.declareCustomModelItem(STRONG_IRON_LONG_SHARP_KNIFE);
        itemModelGenerators.declareCustomModelItem(STRONG_IRON_ZEN_STAFF);
        itemModelGenerators.declareCustomModelItem(STRONG_IRON_DOUBLE_BLADE);

        itemModelGenerators.itemModelOutput.accept(STRONG_DIAMOND_BATTLE_AXE, ItemModelUtils.plainModel(getScale2xModelId(itemModelGenerators, STRONG_DIAMOND_BATTLE_AXE)));
        itemModelGenerators.declareCustomModelItem(STRONG_DIAMOND_CROP);
        itemModelGenerators.declareCustomModelItem(STRONG_DIAMOND_VILLAGER_SOLIDER_AXE);

        itemModelGenerators.declareCustomModelItem(STRONG_AMETHYST_LONG_KNIFE);

        itemModelGenerators.declareCustomModelItem(STRONG_IRON_BIG_MACE);

        itemModelGenerators.generateFlatItem(ACACIA_STICK, flatItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCH_STICK, flatItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRY_STICK, flatItemTemplate);
        itemModelGenerators.generateFlatItem(DARK_OAK_STICK, flatItemTemplate);
        itemModelGenerators.generateFlatItem(JUNGLE_STICK, flatItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROVE_STICK, flatItemTemplate);
        itemModelGenerators.generateFlatItem(PALE_OAK_STICK, flatItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCE_STICK, flatItemTemplate);
        this.generateMtsBow(itemModelGenerators, ACACIA_BOW);
        this.generateMtsBow(itemModelGenerators, BIRCH_BOW);
        this.generateMtsBow(itemModelGenerators, CHERRY_BOW);
        this.generateMtsBow(itemModelGenerators, DARK_OAK_BOW);
        this.generateMtsBow(itemModelGenerators, JUNGLE_BOW);
        this.generateMtsBow(itemModelGenerators, MANGROVE_BOW);
        this.generateMtsBow(itemModelGenerators, PALE_OAK_BOW);
        this.generateMtsBow(itemModelGenerators, SPRUCE_BOW);

        this.generateMtsBow(itemModelGenerators, WITHER_BOW);
        this.generateMtsBow(itemModelGenerators, EMERALD_FORBIDDEN_WARBOW);

        itemModelGenerators.generateFlatItem(STRAWBERRY, flatItemTemplate);
        itemModelGenerators.generateFlatItem(RAW_STRAWBERRY, flatItemTemplate);
        itemModelGenerators.generateFlatItem(RAW_BLUEBERRY, flatItemTemplate);
        itemModelGenerators.generateFlatItem(LEMON, flatItemTemplate);

        itemModelGenerators.generateFlatItem(STORY_BOOK, flatItemTemplate);

        itemModelGenerators.generateFlatItem(ANCIENT_OAK_BOAT, flatItemTemplate);
        itemModelGenerators.generateFlatItem(ANCIENT_OAK_CHEST_BOAT, flatItemTemplate);
        itemModelGenerators.generateFlatItem(MtsItems.ANCIENT_OAK_SIGN, flatItemTemplate);

        itemModelGenerators.generateFlatItem(BROWN_BEAR_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(ACACIANIA_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(BIRCHIA_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(CHERRINIA_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(DENSE_OAKIE_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(JUNMI_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(MANGROLINO_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(OAKIE_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(OAKIE_HEALING_BALL_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(LIGHT_OAKIE_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(SPRUCIA_SPAWN_EGG, flatItemTemplate);
        itemModelGenerators.generateFlatItem(WITHER_SKELETON_ARCHER_SPAWN_EGG, flatItemTemplate);

        itemModelGenerators.generateFlatItem(FRUIT_PICKER, flatItemTemplate);
    }

    public void generateMtsBow(final ItemModelGenerators itemModelGenerators, final Item mtsBowItem) {
        if (!(mtsBowItem instanceof MtsBowItem)) {
            return;
        }
        itemModelGenerators.createFlatItemModel(mtsBowItem, ModelTemplates.BOW);
        this.generateMtsBowInner(itemModelGenerators, (MtsBowItem) mtsBowItem);
    }

    private void generateMtsBowInner(final ItemModelGenerators generators, final MtsBowItem bowItem) {
        ItemModel.Unbaked bowModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(bowItem));
        ItemModel.Unbaked pulling0 = ItemModelUtils.plainModel(generators.createFlatItemModel(bowItem, "_pulling_0", ModelTemplates.BOW));
        ItemModel.Unbaked pulling1 = ItemModelUtils.plainModel(generators.createFlatItemModel(bowItem, "_pulling_1", ModelTemplates.BOW));
        ItemModel.Unbaked pulling2 = ItemModelUtils.plainModel(generators.createFlatItemModel(bowItem, "_pulling_2", ModelTemplates.BOW));
        generators.itemModelOutput
                .accept(
                        bowItem,
                        ItemModelUtils.conditional(
                                ItemModelUtils.isUsingItem(),
                                ItemModelUtils.rangeSelect(new UseDuration(false), 1F / bowItem.chargeDuration(), pulling0, ItemModelUtils.override(pulling1, 0.65F), ItemModelUtils.override(pulling2, 0.9F)),
                                bowModel
                        )
                );
    }

    public Identifier getScale2xModelId(ItemModelGenerators itemModelGenerators, Item item) {
        return MtsItemModelTemplates.SCALE_2X.create(
                item, TextureMapping.singleSlot(TextureSlot.LAYER0, new Material(ModelLocationUtils.getModelLocation(item))),
                itemModelGenerators.modelOutput
        );
    }
}
