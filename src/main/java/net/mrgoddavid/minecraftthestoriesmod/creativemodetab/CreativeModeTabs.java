package net.mrgoddavid.minecraftthestoriesmod.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItems;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import static net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks.*;
import static net.mrgoddavid.minecraftthestoriesmod.item.MtsItems.*;

/**
 * Custom creative mode tabs.
 *
 * @author Mr. GodDavid
 * @since 8/12/2026
 */
public class CreativeModeTabs {

    private CreativeModeTabs() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    public static final CreativeModeTab MTS_OVERWORLD_ITEMS_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Constants.modId("mts_overworld_items"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(MtsItems.STRONG_AMETHYST))
                    .title(Component.translatable("creative_mode_tab.mts.overworld.strong_diamond_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(RAW_STRONG_AMETHYST);
                        output.accept(STRONG_AMETHYST);
                        output.accept(STRONG_AMETHYST_INGOT);
                        output.accept(RAW_STRONG_DIAMOND);
                        output.accept(STRONG_DIAMOND);
                        output.accept(STRONG_DIAMOND_INGOT);
                        output.accept(RAW_STRONG_EMERALD);
                        output.accept(STRONG_EMERALD);
                        output.accept(STRONG_EMERALD_INGOT);
                        output.accept(RAW_STRONG_RUBY);
                        output.accept(STRONG_RUBY);
                        output.accept(STRONG_RUBY_INGOT);
                        output.accept(RAW_STRONG_TOPAZ);
                        output.accept(STRONG_TOPAZ);
                        output.accept(STRONG_TOPAZ_INGOT);
                        output.accept(STRONG_IRON);
                        output.accept(STRONG_IRON_INGOT);
                        output.accept(STRONG_GOLD);
                        output.accept(STRONG_GOLD_INGOT);

                        output.accept(ACACIA_AXE);
                        output.accept(ACACIA_HOE);
                        output.accept(ACACIA_PICKAXE);
                        output.accept(ACACIA_SHOVEL);
                        output.accept(ACACIA_SWORD);
                        output.accept(ACACIA_SPEAR);
                        output.accept(ACACIA_CUDGEL);
                        output.accept(BIRCH_AXE);
                        output.accept(BIRCH_HOE);
                        output.accept(BIRCH_PICKAXE);
                        output.accept(BIRCH_SHOVEL);
                        output.accept(BIRCH_SWORD);
                        output.accept(BIRCH_SPEAR);
                        output.accept(BIRCH_CUDGEL);
                        output.accept(CHERRY_AXE);
                        output.accept(CHERRY_HOE);
                        output.accept(CHERRY_PICKAXE);
                        output.accept(CHERRY_SHOVEL);
                        output.accept(CHERRY_SWORD);
                        output.accept(CHERRY_SPEAR);
                        output.accept(CHERRY_CUDGEL);
                        output.accept(DARK_OAK_AXE);
                        output.accept(DARK_OAK_HOE);
                        output.accept(DARK_OAK_PICKAXE);
                        output.accept(DARK_OAK_SHOVEL);
                        output.accept(DARK_OAK_SWORD);
                        output.accept(DARK_OAK_SPEAR);
                        output.accept(DARK_OAK_CUDGEL);
                        output.accept(JUNGLE_AXE);
                        output.accept(JUNGLE_HOE);
                        output.accept(JUNGLE_PICKAXE);
                        output.accept(JUNGLE_SHOVEL);
                        output.accept(JUNGLE_SWORD);
                        output.accept(JUNGLE_SPEAR);
                        output.accept(JUNGLE_CUDGEL);
                        output.accept(MANGROVE_AXE);
                        output.accept(MANGROVE_HOE);
                        output.accept(MANGROVE_PICKAXE);
                        output.accept(MANGROVE_SHOVEL);
                        output.accept(MANGROVE_SWORD);
                        output.accept(MANGROVE_SPEAR);
                        output.accept(MANGROVE_CUDGEL);
                        output.accept(OAK_CUDGEL);
                        output.accept(PALE_OAK_AXE);
                        output.accept(PALE_OAK_HOE);
                        output.accept(PALE_OAK_PICKAXE);
                        output.accept(PALE_OAK_SHOVEL);
                        output.accept(PALE_OAK_SWORD);
                        output.accept(PALE_OAK_SPEAR);
                        output.accept(PALE_OAK_CUDGEL);
                        output.accept(SPRUCE_AXE);
                        output.accept(SPRUCE_HOE);
                        output.accept(SPRUCE_PICKAXE);
                        output.accept(SPRUCE_SHOVEL);
                        output.accept(SPRUCE_SWORD);
                        output.accept(SPRUCE_SPEAR);
                        output.accept(SPRUCE_CUDGEL);

                        output.accept(EMERALD_SHOVEL);
                        output.accept(EMERALD_PICKAXE);
                        output.accept(EMERALD_AXE);
                        output.accept(EMERALD_HOE);
                        output.accept(EMERALD_SWORD);
                        output.accept(EMERALD_SPEAR);
                        output.accept(STRONG_TOPAZ_SHOVEL);
                        output.accept(STRONG_TOPAZ_PICKAXE);
                        output.accept(STRONG_TOPAZ_AXE);
                        output.accept(STRONG_TOPAZ_HOE);
                        output.accept(STRONG_TOPAZ_SWORD);
                        output.accept(STRONG_TOPAZ_SPEAR);
                        output.accept(STRONG_RUBY_SHOVEL);
                        output.accept(STRONG_RUBY_PICKAXE);
                        output.accept(STRONG_RUBY_AXE);
                        output.accept(STRONG_RUBY_HOE);
                        output.accept(STRONG_RUBY_SWORD);
                        output.accept(STRONG_RUBY_SPEAR);
                        output.accept(STRONG_AMETHYST_SHOVEL);
                        output.accept(STRONG_AMETHYST_PICKAXE);
                        output.accept(STRONG_AMETHYST_AXE);
                        output.accept(STRONG_AMETHYST_HOE);
                        output.accept(STRONG_AMETHYST_SWORD);
                        output.accept(STRONG_AMETHYST_SPEAR);

                        output.accept(TEST_LONG_STICK);
                        output.accept(STRONG_IRON_LONG_SHARP_KNIFE);
                        output.accept(STRONG_IRON_ZEN_STAFF);
                        output.accept(STRONG_IRON_DOUBLE_BLADE);

                        output.accept(STRONG_DIAMOND_BATTLE_AXE);
                        output.accept(STRONG_DIAMOND_CROP);
                        output.accept(STRONG_DIAMOND_VILLAGER_SOLIDER_AXE);

                        output.accept(STRONG_AMETHYST_LONG_KNIFE);

                        output.accept(STRONG_IRON_BIG_MACE);

                        output.accept(FRUIT_PICKER);

                        output.accept(EMERALD_HELMET);
                        output.accept(EMERALD_CHESTPLATE);
                        output.accept(EMERALD_LEGGINGS);
                        output.accept(EMERALD_BOOTS);
                        output.accept(STRONG_TOPAZ_HELMET);
                        output.accept(STRONG_TOPAZ_CHESTPLATE);
                        output.accept(STRONG_TOPAZ_LEGGINGS);
                        output.accept(STRONG_TOPAZ_BOOTS);
                        output.accept(STRONG_RUBY_HELMET);
                        output.accept(STRONG_RUBY_CHESTPLATE);
                        output.accept(STRONG_RUBY_LEGGINGS);
                        output.accept(STRONG_RUBY_BOOTS);
                        output.accept(STRONG_AMETHYST_HELMET);
                        output.accept(STRONG_AMETHYST_CHESTPLATE);
                        output.accept(STRONG_AMETHYST_LEGGINGS);
                        output.accept(STRONG_AMETHYST_BOOTS);

                        output.accept(ACACIA_BOW);
                        output.accept(BIRCH_BOW);
                        output.accept(CHERRY_BOW);
                        output.accept(DARK_OAK_BOW);
                        output.accept(JUNGLE_BOW);
                        output.accept(MANGROVE_BOW);
                        output.accept(PALE_OAK_BOW);
                        output.accept(SPRUCE_BOW);

                        output.accept(WITHER_BOW);
                        output.accept(EMERALD_FORBIDDEN_WARBOW);

                        output.accept(ENRICHER_WASTE_BUCKET);
                        output.accept(BLUE_FUEL_BUCKET);

                        output.accept(HAMMER_OF_CRAFTER);

                        output.accept(ACACIA_STICK);
                        output.accept(BIRCH_STICK);
                        output.accept(CHERRY_STICK);
                        output.accept(DARK_OAK_STICK);
                        output.accept(JUNGLE_STICK);
                        output.accept(MANGROVE_STICK);
                        output.accept(PALE_OAK_STICK);
                        output.accept(SPRUCE_STICK);

                        output.accept(STRONG_IRON_PRESSED_PLATE);
                        output.accept(STRONG_IRON_ZEN_STAFF_STAGE_TWO);
                        output.accept(STRONG_IRON_ZEN_STAFF_STAGE_THREE);
                        output.accept(STRONG_DIAMOND_PRESSED_PLATE);

                        output.accept(STRAWBERRY_SEEDS);
                        output.accept(STRAWBERRY);
                        output.accept(RAW_STRAWBERRY);
                        output.accept(BLUEBERRY);
                        output.accept(RAW_BLUEBERRY);
                        output.accept(LEMON);

                        output.accept(STORY_BOOK);

                        output.accept(BROWN_BEAR_SPAWN_EGG);
                        output.accept(ACACIANIA_SPAWN_EGG);
                        output.accept(BIRCHIA_SPAWN_EGG);
                        output.accept(CHERRINIA_SPAWN_EGG);
                        output.accept(DENSE_OAKIE_SPAWN_EGG);
                        output.accept(JUNMI_SPAWN_EGG);
                        output.accept(MANGROLINO_SPAWN_EGG);
                        output.accept(OAKIE_SPAWN_EGG);
                        output.accept(OAKIE_HEALING_BALL_SPAWN_EGG);
                        output.accept(LIGHT_OAKIE_SPAWN_EGG);
                        output.accept(SPRUCIA_SPAWN_EGG);
                        output.accept(WITHER_SKELETON_ARCHER_SPAWN_EGG);
                    })
                    .build()
    );

    public static final CreativeModeTab MTS_OVERWORLD_BLOCKS_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Constants.modId("mts_overworld_blocks"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(STONE_AMETHYST_ORE))
                    .title(Component.translatable("creative_mode_tab.mts.overworld.strong_diamond_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(DEEPSLATE_AMETHYST_ORE);
                        output.accept(DEEPSLATE_RUBY_ORE);
                        output.accept(DEEPSLATE_TOPAZ_ORE);
                        output.accept(STONE_AMETHYST_ORE);
                        output.accept(STONE_RUBY_ORE);
                        output.accept(STONE_TOPAZ_ORE);
                        output.accept(NETHER_STRONG_RUBY_ORE);
                        output.accept(END_STRONG_AMETHYST_ORE);

                        output.accept(RAW_STRONG_AMETHYST_BLOCK);
                        output.accept(RAW_STRONG_DIAMOND_BLOCK);
                        output.accept(RAW_STRONG_EMERALD_BLOCK);
                        output.accept(RAW_STRONG_RUBY_BLOCK);
                        output.accept(RAW_STRONG_TOPAZ_BLOCK);
                        output.accept(STRONG_AMETHYST_BLOCK);
                        output.accept(STRONG_DIAMOND_BLOCK);
                        output.accept(STRONG_EMERALD_BLOCK);
                        output.accept(STRONG_RUBY_BLOCK);
                        output.accept(STRONG_TOPAZ_BLOCK);
                        output.accept(STRONG_IRON_BLOCK);
                        output.accept(STRONG_GOLD_BLOCK);

                        output.accept(COMPRESSED_WOOD);
                        output.accept(COMPRESSED_WOOD_LOG);
                        output.accept(STRIPPED_COMPRESSED_WOOD);
                        output.accept(STRIPPED_COMPRESSED_WOOD_LOG);
                        output.accept(COMPRESSED_WOOD_PLANKS);
                        output.accept(COMPRESSED_WOOD_FENCE);
                        output.accept(COMPRESSED_WOOD_FENCE_GATE);

                        output.accept(LEMON_TREE_WOOD);
                        output.accept(LEMON_TREE_LOG);
                        output.accept(STRIPPED_LEMON_TREE_WOOD);
                        output.accept(STRIPPED_LEMON_TREE_LOG);
                        output.accept(LEMON_TREE_PLANKS);
                        output.accept(LEMON_TREE_LEAVES);
                        output.accept(FLOWERING_LEMON_TREE_LEAVES);
                        output.accept(MATURED_LEMON_TREE_LEAVES);
                        output.accept(LEMON_TREE_SAPLING);

                        output.accept(ANCIENT_OAK_WOOD);
                        output.accept(ANCIENT_OAK_LOG);
                        output.accept(STRIPPED_ANCIENT_OAK_WOOD);
                        output.accept(STRIPPED_ANCIENT_OAK_LOG);
                        output.accept(ANCIENT_OAK_PLANKS);
                        output.accept(ANCIENT_OAK_LEAVES);
                        output.accept(ANCIENT_OAK_SAPLING);
                        output.accept(ANCIENT_OAK_FENCE);
                        output.accept(ANCIENT_OAK_FENCE_GATE);
                        output.accept(ANCIENT_OAK_SLAB);
                        output.accept(ANCIENT_OAK_STAIRS);
                        output.accept(ANCIENT_OAK_BUTTON);

                        output.accept(DENSE_OAKLIN_GRASS_BLOCK);
                        output.accept(DENSE_OAKLIN_MYCELIUM);
                        output.accept(DENSE_OAKLIN_DIRT);

                        output.accept(STRONG_AMETHYST_FENCE);
                        output.accept(STRONG_AMETHYST_FENCE_GATE);
                        output.accept(STRONG_AMETHYST_WALL);
                        output.accept(RAW_STRONG_AMETHYST_WALL);

                        output.accept(SUPER_CRAFTER_BLOCK);
                        output.accept(ENRICHER);
                        output.accept(ENDER_EXALTER);
                        output.accept(ORE_COMPRESSOR);
                        output.accept(SQUEEZER);
                        output.accept(WOODLIN_POT);
                    })
                    .build()
    );

    public static final CreativeModeTab MTS_OVERWORLD_UPGRADE_SCROLL_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Constants.modId("mts_upgrade_scrolls"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(EPIC_UPGRADE_SCROLL_STAGE_FOUR))
                    .title(Component.translatable("creative_mode_tab.mts.overworld.epic_upgrade_scroll_stage_four"))
                    .displayItems((parameters, output) -> {
                        output.accept(RARE_UPGRADE_SCROLL_STAGE_ONE);
                        output.accept(RARE_UPGRADE_SCROLL_STAGE_TWO);
                        output.accept(RARE_UPGRADE_SCROLL_STAGE_THREE);
                        output.accept(EPIC_UPGRADE_SCROLL_STAGE_ONE);
                        output.accept(EPIC_UPGRADE_SCROLL_STAGE_TWO);
                        output.accept(EPIC_UPGRADE_SCROLL_STAGE_THREE);
                        output.accept(EPIC_UPGRADE_SCROLL_STAGE_FOUR);
                        output.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_ONE);
                        output.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_TWO);
                        output.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_THREE);
                        output.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_FOUR);
                        output.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_FIVE);
                    }).build()
    );

    public static final CreativeModeTab MTS_OVERWORLD_TOOLS_AND_UTILITIES = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Constants.modId("mts_tools_and_utilities"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(STRONG_AMETHYST_PICKAXE))
                    .title(Component.translatable("creative_mode_tab.mts.overworld.tools_and_utilities"))
                    .displayItems((parameters, output) -> {
                        output.accept(ANCIENT_OAK_BOAT);
                    })
                    .build()
    );

    public static void register() {
        MtsLogger.info("Creative Mode Tabs");
    }
}
