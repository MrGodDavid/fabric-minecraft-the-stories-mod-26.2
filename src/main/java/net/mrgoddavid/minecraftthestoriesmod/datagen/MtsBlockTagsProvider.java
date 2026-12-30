package net.mrgoddavid.minecraftthestoriesmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks;
import net.mrgoddavid.minecraftthestoriesmod.tags.MtsTags;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

import static net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks.*;

/**
 * Adapts the {@link BlockTagsProvider} class. Generates the JSON files tags of mod blocks. A tag is a collection of
 * blocks, items, or entities. Basically, a tag is whatever type of thing that we're adding. Tages give us a common
 * purpose. For example, you have all kinds of fenses in a fense tag, or all the minable blocks of
 * {@code Iron Pickaxe} in a {@code Needs_Iron_Pickaxe} (or equivlanet) tag.
 *
 * @author Mr. GodDavid
 * @since 8/14/2026
 */
public class MtsBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {

    public MtsBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
        MtsLogger.info("Data Of Custom Blocks");
    }

    /**
     * Implement this method and then use {@link FabricTagsProvider#builder} to get and register new tag builders.
     *
     * @param registries registries.
     */
    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(MtsBlocks.getResourceKey(STONE_AMETHYST_ORE))
                .add(MtsBlocks.getResourceKey(DEEPSLATE_AMETHYST_ORE))
                .add(MtsBlocks.getResourceKey(RAW_STRONG_AMETHYST_BLOCK))
                .add(MtsBlocks.getResourceKey(STRONG_AMETHYST_BLOCK))
                .add(MtsBlocks.getResourceKey(RAW_STRONG_DIAMOND_BLOCK))
                .add(MtsBlocks.getResourceKey(STRONG_DIAMOND_BLOCK))
                .add(MtsBlocks.getResourceKey(RAW_STRONG_EMERALD_BLOCK))
                .add(MtsBlocks.getResourceKey(STRONG_EMERALD_BLOCK))
                .add(MtsBlocks.getResourceKey(STONE_TOPAZ_ORE))
                .add(MtsBlocks.getResourceKey(DEEPSLATE_TOPAZ_ORE))
                .add(MtsBlocks.getResourceKey(RAW_STRONG_TOPAZ_BLOCK))
                .add(MtsBlocks.getResourceKey(STRONG_TOPAZ_BLOCK))
                .add(MtsBlocks.getResourceKey(STONE_RUBY_ORE))
                .add(MtsBlocks.getResourceKey(DEEPSLATE_RUBY_ORE))
                .add(MtsBlocks.getResourceKey(RAW_STRONG_RUBY_BLOCK))
                .add(MtsBlocks.getResourceKey(STRONG_RUBY_BLOCK))
                .add(MtsBlocks.getResourceKey(STRONG_AMETHYST_FENCE))
                .add(MtsBlocks.getResourceKey(STRONG_AMETHYST_FENCE_GATE))
                .add(MtsBlocks.getResourceKey(STRONG_AMETHYST_WALL))
                .add(MtsBlocks.getResourceKey(NETHER_STRONG_RUBY_ORE))
                .add(MtsBlocks.getResourceKey(END_STRONG_AMETHYST_ORE))

                .add(MtsBlocks.getResourceKey(ENRICHER))
                .add(MtsBlocks.getResourceKey(ENDER_EXALTER))
                .add(MtsBlocks.getResourceKey(ORE_COMPRESSOR))
                .add(MtsBlocks.getResourceKey(WOODLIN_POT));

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD))
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD_LOG))
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD_PLANKS))
                .add(MtsBlocks.getResourceKey(STRIPPED_COMPRESSED_WOOD))
                .add(MtsBlocks.getResourceKey(STRIPPED_COMPRESSED_WOOD_LOG))

                .add(MtsBlocks.getResourceKey(LEMON_TREE_WOOD))
                .add(MtsBlocks.getResourceKey(LEMON_TREE_LOG))
                .add(MtsBlocks.getResourceKey(STRIPPED_LEMON_TREE_WOOD))
                .add(MtsBlocks.getResourceKey(STRIPPED_LEMON_TREE_LOG))
                .add(MtsBlocks.getResourceKey(LEMON_TREE_PLANKS))

                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_WOOD))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_LOG))
                .add(MtsBlocks.getResourceKey(STRIPPED_ANCIENT_OAK_WOOD))
                .add(MtsBlocks.getResourceKey(STRIPPED_ANCIENT_OAK_LOG))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_PLANKS))

                .add(MtsBlocks.getResourceKey(SUPER_CRAFTER_BLOCK))
                .add(MtsBlocks.getResourceKey(SQUEEZER));

        tag(BlockTags.WOODEN_FENCES)
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD_FENCE))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_FENCE));
        tag(BlockTags.FENCES)
                .add(MtsBlocks.getResourceKey(STRONG_AMETHYST_FENCE));

        tag(BlockTags.FENCE_GATES)
                .add(MtsBlocks.getResourceKey(STRONG_AMETHYST_FENCE_GATE))
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD_FENCE_GATE))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_FENCE_GATE));

        tag(BlockTags.WALLS)
                .add(MtsBlocks.getResourceKey(STRONG_AMETHYST_WALL))
                .add(MtsBlocks.getResourceKey(RAW_STRONG_AMETHYST_WALL));

        this.pleaseLeaveThisMethodAlone();

        tag(MtsTags.Blocks.INCORRECT_FOR_STRONG_DIAMOND_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_RUBY_TOOL);

        tag(MtsTags.Blocks.INCORRECT_FOR_STRONG_EMERALD_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_TOPAZ_TOOL);

        tag(MtsTags.Blocks.INCORRECT_FOR_STRONG_IRON_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        tag(MtsTags.Blocks.INCORRECT_FOR_STRONG_GOLD_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        tag(MtsTags.Blocks.NEEDS_STRONG_DIAMOND_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_RUBY_TOOL);

        tag(MtsTags.Blocks.NEEDS_STRONG_EMERALD_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_TOPAZ_TOOL);

        tag(MtsTags.Blocks.NEEDS_STRONG_IRON_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        tag(MtsTags.Blocks.NEEDS_STRONG_GOLD_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        // #################################################################################################################
        // #                                          MTS CUSTOM CROP TAG                                                  #
        // #################################################################################################################
        tag(BlockTags.CROPS)
                .add(MtsBlocks.getResourceKey(STRAWBERRY_CROP));

        // #################################################################################################################
        // #                                          MTS CUSTOM TREE TYPE                                                 #
        // #################################################################################################################
        tag(MtsTags.Blocks.COMPRESSED_LOGS)
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD))
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD_LOG))
                .add(MtsBlocks.getResourceKey(STRIPPED_COMPRESSED_WOOD))
                .add(MtsBlocks.getResourceKey(STRIPPED_COMPRESSED_WOOD_LOG))
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD_PLANKS));

        tag(MtsTags.Blocks.LEMON_TREE_LOGS)
                .add(MtsBlocks.getResourceKey(LEMON_TREE_WOOD))
                .add(MtsBlocks.getResourceKey(LEMON_TREE_LOG))
                .add(MtsBlocks.getResourceKey(LEMON_TREE_WOOD))
                .add(MtsBlocks.getResourceKey(LEMON_TREE_LOG));

        tag(MtsTags.Blocks.ANCIENT_OAK_LOGS)
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_WOOD))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_LOG))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_WOOD))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_LOG));

        tag(BlockTags.LOGS)
                .addTag(MtsTags.Blocks.COMPRESSED_LOGS)
                .addTag(MtsTags.Blocks.LEMON_TREE_LOGS)
                .addTag(MtsTags.Blocks.ANCIENT_OAK_LOGS);

        tag(BlockTags.PLANKS)
                .add(MtsBlocks.getResourceKey(COMPRESSED_WOOD_PLANKS))
                .add(MtsBlocks.getResourceKey(LEMON_TREE_PLANKS))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_PLANKS));

        tag(BlockTags.LEAVES)
                .add(MtsBlocks.getResourceKey(LEMON_TREE_LEAVES))
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_LEAVES));

        tag(BlockTags.FLOWER_POTS)
                .add(MtsBlocks.getResourceKey(POTTED_LEMON_TREE_SAPLING))
                .add(MtsBlocks.getResourceKey(POTTED_ANCIENT_OAK_SAPLING));

        tag(BlockTags.SIGNS)
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_SIGN));

        tag(BlockTags.WALL_SIGNS)
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_WALL_SIGN));

        tag(BlockTags.WOODEN_STAIRS)
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_STAIRS));

        tag(BlockTags.WOODEN_BUTTONS)
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_BUTTON));

        tag(BlockTags.WOODEN_SLABS)
                .add(MtsBlocks.getResourceKey(ANCIENT_OAK_SLAB));

        tag(MtsTags.Entities.OAKIE_GROWABLE)
                .add(BlockItemIds.SWEET_BERRY_CROP.block())
                .add(BlockItemIds.GLOW_BERRY_CROP.block())
                .add(BlockIds.CAVE_VINES_PLANT)
                .addTag(BlockTags.CROPS);
    }

    /**
     * Basically changes the vanilla mining level stuffs.
     */
    private void pleaseLeaveThisMethodAlone() {
        // ######################################### NO TOUCHING ZONE START ##############################################

        /* ========================================================================================================
        Ranking tier:
        (Low)                                                                                             (High)
        Wooden -> Stone -> Gold -> Iron -> Copper -> Emerald -> Diamond -> Topaz -> Ruby -> Netherite -> Amethyst
        ======================================================================================================== */

        // This bastard took me 4 hours. 4 hours of painfully debugging.
        // Even ChatGPT was confused of my code, LMFAO.
        // No matter how curious you are, do not touch these code and all the JSON files in data/minecraft/block/ and
        // data/minecraft-the-stories-mod/tag/block/.
        // May my lord protect any person from touching these lines of code.
        // I wrote the mechanism on my notebook, so I won't forget the logic behind it. Hopefully I will still be able to
        // figure out my notes in the future.
        // (Whisper: I forgot everything; cite: 10/28/2026)
        // ===============================
        // Total time has wasted: 2h.
        // ===============================
        tag(BlockTags.NEEDS_IRON_TOOL);

        tag(MtsTags.Blocks.NEEDS_EMERALD_TOOL)
                .add(MtsBlocks.getResourceKey(Blocks.DIAMOND_ORE))
                .add(MtsBlocks.getResourceKey(Blocks.DEEPSLATE_DIAMOND_ORE))
                .addTag(BlockTags.NEEDS_IRON_TOOL);

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(MtsBlocks.getResourceKey(STONE_TOPAZ_ORE))
                .add(MtsBlocks.getResourceKey(DEEPSLATE_TOPAZ_ORE));

        tag(MtsTags.Blocks.NEEDS_STRONG_TOPAZ_TOOL)
                .add(MtsBlocks.getResourceKey(STONE_TOPAZ_ORE))
                .add(MtsBlocks.getResourceKey(DEEPSLATE_TOPAZ_ORE))
                .add(MtsBlocks.getResourceKey(NETHER_STRONG_RUBY_ORE))
                .add(MtsBlocks.getResourceKey(STONE_RUBY_ORE))
                .add(MtsBlocks.getResourceKey(DEEPSLATE_RUBY_ORE));

        tag(MtsTags.Blocks.NEEDS_STRONG_RUBY_TOOL)
                .add(MtsBlocks.getResourceKey(Blocks.ANCIENT_DEBRIS))
                .add(MtsBlocks.getResourceKey(Blocks.NETHERITE_BLOCK))
                .add(MtsBlocks.getResourceKey(Blocks.OBSIDIAN))
                .add(MtsBlocks.getResourceKey(NETHER_STRONG_RUBY_ORE))
                .add(MtsBlocks.getResourceKey(STONE_RUBY_ORE))
                .add(MtsBlocks.getResourceKey(DEEPSLATE_RUBY_ORE));

        tag(MtsTags.Blocks.NEEDS_STRONG_AMETHYST_TOOL)
                .add(MtsBlocks.getResourceKey(END_STRONG_AMETHYST_ORE))
                .add(MtsBlocks.getResourceKey(STONE_AMETHYST_ORE))
                .add(MtsBlocks.getResourceKey(DEEPSLATE_AMETHYST_ORE));

        tag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .add(MtsBlocks.getResourceKey(Blocks.DIAMOND_ORE))
                .add(MtsBlocks.getResourceKey(Blocks.DEEPSLATE_DIAMOND_ORE))
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_TOPAZ_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_RUBY_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_AMETHYST_TOOL);

        tag(MtsTags.Blocks.INCORRECT_FOR_EMERALD_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_TOPAZ_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_RUBY_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_AMETHYST_TOOL);

        tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .add(MtsBlocks.getResourceKey(Blocks.ANCIENT_DEBRIS))
                .add(MtsBlocks.getResourceKey(Blocks.NETHERITE_BLOCK))
                .add(MtsBlocks.getResourceKey(Blocks.OBSIDIAN))
                .addTag(MtsTags.Blocks.NEEDS_STRONG_RUBY_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_AMETHYST_TOOL);

        tag(MtsTags.Blocks.INCORRECT_FOR_STRONG_TOPAZ_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_AMETHYST_TOOL);

        tag(MtsTags.Blocks.INCORRECT_FOR_STRONG_RUBY_TOOL)
                .addTag(MtsTags.Blocks.NEEDS_STRONG_AMETHYST_TOOL);

        tag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL);

        tag(MtsTags.Blocks.INCORRECT_FOR_STRONG_AMETHYST_TOOL);

        // ######################################### NO TOUCHING ZONE END ################################################
    }
}
