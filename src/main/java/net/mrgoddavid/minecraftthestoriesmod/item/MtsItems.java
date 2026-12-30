package net.mrgoddavid.minecraftthestoriesmod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;
import net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks;
import net.mrgoddavid.minecraftthestoriesmod.item.content.*;
import net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction.CursedItem;
import net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction.HydratableItem;
import net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction.MtsBowItem;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;
import net.mrgoddavid.minecraftthestoriesmod.fluid.MtsFluids;
import net.mrgoddavid.minecraftthestoriesmod.registries.food.MtsFoods;
import net.mrgoddavid.minecraftthestoriesmod.item.content.story_block.AnimationTestItem;
import net.mrgoddavid.minecraftthestoriesmod.item.content.story_block.StoryBookItem;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTypes;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.TooltipLineBreaker;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.world.food.DietaryWaterProperties;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;

import static net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks.*;

/**
 * Holds all mod items.
 *
 * @author Mr. GodDavid
 * @since 8/12/2026
 */
@SuppressWarnings({"deprecation", "NullableProblems", "OptionalGetWithoutIsPresent", "SpellCheckingInspection"})
public final class MtsItems {

    // Custom mod items go here.
    public static final Item ENRICHER_WASTE_BUCKET = registerItem("enricher_waste_bucket",
            properties -> new BucketItem(MtsFluids.ENRICHER_WASTE_STILL, properties.craftRemainder(Items.BUCKET).stacksTo(1)) {
                @Override
                public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                    appendConditionalTooltip(builder, Minecraft.getInstance().hasShiftDown(), shiftDown -> shiftDown
                            ? new TooltipLineBreaker(Constants.Universal.LINE_LENGTH, "tooltip.minecraft-the-stories.enricher_waste_bucket.shift_down").linebreak()
                            : Constants.Universal.SHIFT_DOWN_TOOLTIP_INFORMATION);
                    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                }
            });
    public static final Item BLUE_FUEL_BUCKET = registerItem("blue_fuel_bucket",
            properties -> new BucketItem(MtsFluids.BLUE_FUEL_STILL, properties.craftRemainder(Items.BUCKET).stacksTo(1)) {
                @Override
                public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                    appendConditionalTooltip(builder, Minecraft.getInstance().hasShiftDown(), shiftDown -> shiftDown
                            ? new TooltipLineBreaker(Constants.Universal.LINE_LENGTH, "tooltip.minecraft-the-stories.blue_fuel_bucket.shift_down").linebreak()
                            : Constants.Universal.SHIFT_DOWN_TOOLTIP_INFORMATION);
                    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                }
            });

    public static final Item STORY_BOOK = registerItem("story_book",
            properties -> new StoryBookItem(properties.craftRemainder(Items.BOOK).stacksTo(1).rarity(Rarity.EPIC)));

    // #################################################################################################################
    // #                                              MTS EASTER EGG ITEMS                                             #
    // #################################################################################################################
    public static final Item BROKEN_IRON_PICKAXE = registerItem("broken_iron_pickaxe", properties -> new CursedItem(properties, MobEffects.MINING_FATIGUE));
    public static final Item BROKEN_DIAMOND_PICKAXE = registerItem("broken_diamond_pickaxe", properties -> new CursedItem(properties, MobEffects.MINING_FATIGUE));
    public static final Item PUBLIC_ENEMY_EFFECT_ICON = registerItem("public_enemy", properties -> new CursedItem(properties, MtsMobEffects.PUBLIC_ENEMY));

    public static final Item HAMMER_OF_CRAFTER = registerItem("hammer_of_crafter", properties -> new AxeItem(MtsItemToolMaterials.STRONG_RUBY,
            5.8f, -3.3f, properties.durability(1200).enchantable(20).rarity(Rarity.UNCOMMON)));

    // #################################################################################################################
    // #                                           MTS CUSTOM WOODEN ITEMS                                             #
    // #################################################################################################################
    public static final Item ANCIENT_OAK_BOAT = registerItem("ancient_oak_boat", properties -> new BoatItem(MtsEntityTypes.ANCIENT_OAK_BOAT, properties.stacksTo(1)));
    public static final Item ANCIENT_OAK_CHEST_BOAT = registerItem("ancient_oak_chest_boat", properties -> new BoatItem(MtsEntityTypes.ANCIENT_OAK_CHEST_BOAT, properties.stacksTo(1)));
    public static final Item ANCIENT_OAK_SIGN = registerBlock(
            "ancient_oak_sign", MtsBlocks.ANCIENT_OAK_SIGN, (block, properties) -> new SignItem(block, ANCIENT_OAK_WALL_SIGN,
                    properties.stacksTo(16)));
    public static final Item ANCIENT_OAK_SHELF = registerBlock(
            "ancient_oak_shelf", MtsBlocks.ANCIENT_OAK_SHELF, properties -> properties.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));

    // #################################################################################################################
    // #                                              MTS CUSTOM FOOD                                                  #
    // #################################################################################################################
    public static final Item STRAWBERRY_SEEDS = registerItem("strawberry_seeds", properties -> new BlockItem(STRAWBERRY_CROP, properties.useBlockDescriptionPrefix()));
    public static final Item STRAWBERRY = registerItem("strawberry", properties -> new HydratableItem(
            new DietaryWaterProperties.Builder()
                    .thirstRestoration(3)
                    .thirstExhaustion(-2)
                    .build(),
            properties.food(MtsFoods.STRAWBERRY, MtsFoods.STRAWBERRY_CONSUMABLE)));
    public static final Item RAW_STRAWBERRY = registerItem("raw_strawberry", properties -> new HydratableItem(
            new DietaryWaterProperties.Builder()
                    .thirstRestoration(-2)
                    .thirstExhaustion(3)
                    .build(),
            properties.food(MtsFoods.RAW_STRAWBERRY, MtsFoods.RAW_STRAWBERRY_CONSUMABLE)));
    public static final Item RAW_BLUEBERRY = registerItem("raw_blueberry", properties -> new HydratableItem(
            new DietaryWaterProperties.Builder()
                    .thirstRestoration(-2)
                    .thirstExhaustion(3)
                    .build(),
            properties.food(MtsFoods.RAW_BLUEBERRY, MtsFoods.RAW_BLUEBERRY_CONSUMABLE)));
    public static final Item BLUEBERRY = registerItem("blueberry", properties -> new HydratableItem(
            new DietaryWaterProperties.Builder()
                    .thirstRestoration(2)
                    .thirstExhaustion(-2)
                    .build(),
            BLUEBERRY_BUSH, properties.useBlockDescriptionPrefix().food(MtsFoods.BLUEBERRY, MtsFoods.BLUEBERRY_CONSUMABLE)));
    public static final Item LEMON = registerItem("lemon", properties -> new HydratableItem(
            new DietaryWaterProperties.Builder()
                    .thirstRestoration(1)
                    .thirstExhaustion(-2)
                    .build(),
            properties.useBlockDescriptionPrefix().food(MtsFoods.LEMON, MtsFoods.LEMON_CONSUMABLE)));

    // #################################################################################################################
    // #                                                NATURAL ITEMS                                                  #
    // #################################################################################################################
    public static final Item ACACIA_STICK = registerItem("acacia_stick", Item::new);
    public static final Item BIRCH_STICK = registerItem("birch_stick", Item::new);
    public static final Item CHERRY_STICK = registerItem("cherry_stick", Item::new);
    public static final Item DARK_OAK_STICK = registerItem("dark_oak_stick", Item::new);
    public static final Item JUNGLE_STICK = registerItem("jungle_stick", Item::new);
    public static final Item MANGROVE_STICK = registerItem("mangrove_stick", Item::new);
    public static final Item PALE_OAK_STICK = registerItem("pale_oak_stick", Item::new);
    public static final Item SPRUCE_STICK = registerItem("spruce_stick", Item::new);

    // #################################################################################################################
    // #                                               UPGRADE SCROLLS                                                 #
    // #################################################################################################################
    public static final Item RARE_UPGRADE_SCROLL_STAGE_ONE = registerItem("rare_upgrade_scroll_stage_one", Item::new);
    public static final Item RARE_UPGRADE_SCROLL_STAGE_TWO = registerItem("rare_upgrade_scroll_stage_two", Item::new);
    public static final Item RARE_UPGRADE_SCROLL_STAGE_THREE = registerItem("rare_upgrade_scroll_stage_three", Item::new);
    public static final Item EPIC_UPGRADE_SCROLL_STAGE_ONE = registerItem("epic_upgrade_scroll_stage_one", Item::new);
    public static final Item EPIC_UPGRADE_SCROLL_STAGE_TWO = registerItem("epic_upgrade_scroll_stage_two", Item::new);
    public static final Item EPIC_UPGRADE_SCROLL_STAGE_THREE = registerItem("epic_upgrade_scroll_stage_three", Item::new);
    public static final Item EPIC_UPGRADE_SCROLL_STAGE_FOUR = registerItem("epic_upgrade_scroll_stage_four", Item::new);
    public static final Item LEGENDARY_UPGRADE_SCROLL_STAGE_ONE = registerItem("legendary_upgrade_scroll_stage_one", Item::new);
    public static final Item LEGENDARY_UPGRADE_SCROLL_STAGE_TWO = registerItem("legendary_upgrade_scroll_stage_two", Item::new);
    public static final Item LEGENDARY_UPGRADE_SCROLL_STAGE_THREE = registerItem("legendary_upgrade_scroll_stage_three", Item::new);
    public static final Item LEGENDARY_UPGRADE_SCROLL_STAGE_FOUR = registerItem("legendary_upgrade_scroll_stage_four", Item::new);
    public static final Item LEGENDARY_UPGRADE_SCROLL_STAGE_FIVE = registerItem("legendary_upgrade_scroll_stage_five", Item::new);

    // #################################################################################################################
    // #                                                NEW ORES ITEMS                                                 #
    // #################################################################################################################
    public static final Item RAW_STRONG_AMETHYST = registerItem("raw_strong_amethyst", Item::new);
    public static final Item RAW_STRONG_DIAMOND = registerItem("raw_strong_diamond", Item::new);
    public static final Item RAW_STRONG_EMERALD = registerItem("raw_strong_emerald", Item::new);
    public static final Item RAW_STRONG_RUBY = registerItem("raw_strong_ruby", Item::new);
    public static final Item RAW_STRONG_TOPAZ = registerItem("raw_strong_topaz", Item::new);
    public static final Item STRONG_AMETHYST = registerItem("strong_amethyst", Item::new);
    public static final Item STRONG_AMETHYST_INGOT = registerItem("strong_amethyst_ingot", Item::new);
    public static final Item STRONG_DIAMOND = registerItem("strong_diamond", Item::new);
    public static final Item STRONG_DIAMOND_INGOT = registerItem("strong_diamond_ingot", Item::new);
    public static final Item STRONG_EMERALD = registerItem("strong_emerald", Item::new);
    public static final Item STRONG_EMERALD_INGOT = registerItem("strong_emerald_ingot", Item::new);
    public static final Item STRONG_GOLD = registerItem("strong_gold", Item::new);
    public static final Item STRONG_GOLD_INGOT = registerItem("strong_gold_ingot", Item::new);
    public static final Item STRONG_IRON_INGOT = registerItem("strong_iron_ingot", Item::new);
    public static final Item STRONG_IRON = registerItem("strong_iron", Item::new);
    public static final Item STRONG_RUBY = registerItem("strong_ruby", Item::new);
    public static final Item STRONG_RUBY_INGOT = registerItem("strong_ruby_ingot", Item::new);
    public static final Item STRONG_TOPAZ = registerItem("strong_topaz", Item::new);
    public static final Item STRONG_TOPAZ_INGOT = registerItem("strong_topaz_ingot", Item::new);

    // #################################################################################################################
    // #                                                AMETHYST TOOLS                                                 #
    // #################################################################################################################
    public static final Item STRONG_AMETHYST_AXE = registerItem("strong_amethyst_axe", properties -> new AxeItem(MtsItemToolMaterials.STRONG_AMETHYST, 6f, -3.2f, properties.fireResistant()));
    public static final Item STRONG_AMETHYST_HOE = registerItem("strong_amethyst_hoe", properties -> new HoeItem(MtsItemToolMaterials.STRONG_AMETHYST, 0f, -3.0f, properties.fireResistant()));
    public static final Item STRONG_AMETHYST_PICKAXE = registerItem("strong_amethyst_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.STRONG_AMETHYST, 1f, -2.8f).fireResistant()));
    public static final Item STRONG_AMETHYST_SHOVEL = registerItem("strong_amethyst_shovel", properties -> new ShovelItem(MtsItemToolMaterials.STRONG_AMETHYST, 1.5f, -3.0f, properties.fireResistant()));
    public static final Item STRONG_AMETHYST_SPEAR = registerItem("strong_amethyst_spear", properties ->
            new Item(properties.spear(MtsItemToolMaterials.STRONG_AMETHYST,
                    0.95f, 0.95f, 0.6f, 2.5f, 11.0f, 6.75f, 5.1f, 8.25f, 4.6f).fireResistant()));
    public static final Item STRONG_AMETHYST_SWORD = registerItem("strong_amethyst_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.STRONG_AMETHYST, 3.0f, -2.4f).fireResistant()));

    public static final Item STRONG_AMETHYST_HELMET = registerItem("strong_amethyst_helmet", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.AMETHYST_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item STRONG_AMETHYST_CHESTPLATE = registerItem("strong_amethyst_chestplate", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.AMETHYST_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item STRONG_AMETHYST_LEGGINGS = registerItem("strong_amethyst_leggings", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.AMETHYST_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item STRONG_AMETHYST_BOOTS = registerItem("strong_amethyst_boots", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.AMETHYST_ARMOR_MATERIAL, ArmorType.BOOTS)));

    // #################################################################################################################
    // #                                                EMERALD TOOLS                                                  #
    // #################################################################################################################
    public static final Item EMERALD_AXE = registerItem("emerald_axe", properties -> new AxeItem(MtsItemToolMaterials.EMERALD, 6f, -3.2f, properties));
    public static final Item EMERALD_HOE = registerItem("emerald_hoe", properties -> new HoeItem(MtsItemToolMaterials.EMERALD, 0f, -3.0f, properties));
    public static final Item EMERALD_PICKAXE = registerItem("emerald_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.EMERALD, 1f, -2.8f)));
    public static final Item EMERALD_SHOVEL = registerItem("emerald_shovel", properties -> new ShovelItem(MtsItemToolMaterials.EMERALD, 1.5f, -3.0f, properties));
    public static final Item EMERALD_SPEAR = registerItem("emerald_spear", properties ->
            new Item(properties.spear(MtsItemToolMaterials.EMERALD,
                    1.0f, 1.0f, 1.0f, 2.75f, 11.5f, 6.75f, 5.1f, 11.0f, 4.6f)));
    public static final Item EMERALD_SWORD = registerItem("emerald_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.EMERALD, 3.0f, -2.4f)));

    public static final Item EMERALD_HELMET = registerItem("emerald_helmet", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.EMERALD_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item EMERALD_CHESTPLATE = registerItem("emerald_chestplate", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.EMERALD_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item EMERALD_LEGGINGS = registerItem("emerald_leggings", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.EMERALD_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item EMERALD_BOOTS = registerItem("emerald_boots", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.EMERALD_ARMOR_MATERIAL, ArmorType.BOOTS)));

    // #################################################################################################################
    // #                                                RUBY TOOLS                                                     #
    // #################################################################################################################
    public static final Item STRONG_RUBY_AXE = registerItem("strong_ruby_axe", properties -> new AxeItem(MtsItemToolMaterials.STRONG_RUBY, 6f, -3.2f, properties.fireResistant()));
    public static final Item STRONG_RUBY_HOE = registerItem("strong_ruby_hoe", properties -> new HoeItem(MtsItemToolMaterials.STRONG_RUBY, 0f, -3.0f, properties.fireResistant()));
    public static final Item STRONG_RUBY_PICKAXE = registerItem("strong_ruby_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.STRONG_RUBY, 1f, -2.8f).fireResistant()));
    public static final Item STRONG_RUBY_SHOVEL = registerItem("strong_ruby_shovel", properties -> new ShovelItem(MtsItemToolMaterials.STRONG_RUBY, 1.5f, -3.0f, properties.fireResistant()));
    public static final Item STRONG_RUBY_SPEAR = registerItem("strong_ruby_spear", properties ->
            new Item(properties.spear(MtsItemToolMaterials.STRONG_RUBY,
                    1.15f, 1.05f, 0.55f, 2.75f, 10.0f, 6.75f, 5.1f, 9.25f, 4.6f).fireResistant()));
    public static final Item STRONG_RUBY_SWORD = registerItem("strong_ruby_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.STRONG_RUBY, 3.0f, -2.4f).fireResistant()));

    public static final Item STRONG_RUBY_HELMET = registerItem("strong_ruby_helmet", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item STRONG_RUBY_CHESTPLATE = registerItem("strong_ruby_chestplate", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item STRONG_RUBY_LEGGINGS = registerItem("strong_ruby_leggings", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item STRONG_RUBY_BOOTS = registerItem("strong_ruby_boots", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.BOOTS)));

    // #################################################################################################################
    // #                                                TOPAZ TOOLS                                                    #
    // #################################################################################################################
    public static final Item STRONG_TOPAZ_AXE = registerItem("strong_topaz_axe", properties -> new AxeItem(MtsItemToolMaterials.STRONG_TOPAZ, 6f, -3.2f, properties));
    public static final Item STRONG_TOPAZ_HOE = registerItem("strong_topaz_hoe", properties -> new HoeItem(MtsItemToolMaterials.STRONG_TOPAZ, 0f, -3.0f, properties));
    public static final Item STRONG_TOPAZ_PICKAXE = registerItem("strong_topaz_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.STRONG_TOPAZ, 1f, -2.8f)));
    public static final Item STRONG_TOPAZ_SHOVEL = registerItem("strong_topaz_shovel", properties -> new ShovelItem(MtsItemToolMaterials.STRONG_TOPAZ, 1.5f, -3.0f, properties));
    public static final Item STRONG_TOPAZ_SPEAR = registerItem("strong_topaz_spear", properties ->
            new Item(properties.spear(MtsItemToolMaterials.STRONG_TOPAZ,
                    1.11f, 0.85f, 0.75f, 3.0f, 11.0f, 7.0f, 3.3f, 9.75f, 4.6f)));
    public static final Item STRONG_TOPAZ_SWORD = registerItem("strong_topaz_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.STRONG_TOPAZ, 3.0f, -2.4f)));

    public static final Item STRONG_TOPAZ_HELMET = registerItem("strong_topaz_helmet", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.TOPAZ_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item STRONG_TOPAZ_CHESTPLATE = registerItem("strong_topaz_chestplate", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.TOPAZ_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item STRONG_TOPAZ_LEGGINGS = registerItem("strong_topaz_leggings", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.TOPAZ_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item STRONG_TOPAZ_BOOTS = registerItem("strong_topaz_boots", properties -> new Item(properties.humanoidArmor(MtsArmorMaterials.TOPAZ_ARMOR_MATERIAL, ArmorType.BOOTS)));

    // #################################################################################################################
    // #                                             CUSTOM BOWS                                                       #
    // #################################################################################################################
    // # O (0) = Neutral buff, N (-1) = Negative buff, P (+1) = Positive buff.                                         #
    // # Oak Bow:         durability: 378,    arrow_damage: 2.0F,    charging_speed: 20.0F,  uncertainty: 1.0F  (OOOO) #
    // # Acacia Bow:      durability: 1.5x,   arrow_damage: 1.5x,    charging_speed: 0.5x ,  uncertainty: 1.5x  (PPNN) #
    // # Birch Bow:       durability: 1.0x,   arrow_damage: 0.75x,   charging_speed: 1.25x,  uncertainty: 1.0x  (ONPN) #
    // # Cherry Bow:      durability: 0.5x,   arrow_damage: 0.75x,   charging_speed: 2.0x,   uncertainty: 0.75x (NNPP) #
    // # Dark Oak Bow:    durability: 1.0x,   arrow_damage: 1.0x,    charging_speed: 1.0x,   uncertainty: 1.0x  (OOOO) #
    // # Jungle Bow:      durability: 2.0x,   arrow_damage: 1.5x,    charging_speed: 0.5x,   uncertainty: 2.0x  (PPNN) #
    // # Mangrove Bow:    durability: 0.75x,  arrow_damage: 1.25x,   charging_speed: 1.25x,  uncertainty: 1.25x (NPNP) #
    // # Pale Oak Bow:    durability: 1.0x,   arrow_damage: 1.0x,    charging_speed: 1.0x,   uncertainty: 1.0x  (OOOO) #
    // # Spruce Bow:      durability: 0.5x,   arrow_damage: 0.75x,   charging_speed: 2.5x,   uncertainty: 1.25x (NNPP) #
    // # charge_duration = 20.0F / ratio                                                                               #
    // #################################################################################################################
    public static final Item ACACIA_BOW = registerItem("acacia_bow", properties -> new MtsBowItem(MtsItemToolMaterials.ACACIA_BOW, properties, new MtsBowItem.Attribute.Builder()
            .damage(3.0F)
            .chargeDuration(40.0F)
            .uncertainty(1.5F)
            .build()));
    public static final Item BIRCH_BOW = registerItem("birch_bow", properties -> new MtsBowItem(MtsItemToolMaterials.BIRCH_BOW, properties, new MtsBowItem.Attribute.Builder()
            .damage(1.5F)
            .chargeDuration(16.0F)
            .uncertainty(1.0F)
            .build()));
    public static final Item CHERRY_BOW = registerItem("cherry_bow", properties -> new MtsBowItem(MtsItemToolMaterials.CHERRY_BOW, properties, new MtsBowItem.Attribute.Builder()
            .damage(1.5F)
            .chargeDuration(10.0F)
            .uncertainty(0.75F)
            .build()));
    public static final Item DARK_OAK_BOW = registerItem("dark_oak_bow", properties -> new MtsBowItem(MtsItemToolMaterials.DARK_OAK_BOW, properties, new MtsBowItem.Attribute.Builder()
            .damage(2.0F)
            .chargeDuration(20.0F)
            .uncertainty(1.0F)
            .build()));
    public static final Item JUNGLE_BOW = registerItem("jungle_bow", properties -> new MtsBowItem(MtsItemToolMaterials.JUNGLE_BOW, properties, new MtsBowItem.Attribute.Builder()
            .damage(3.0F)
            .chargeDuration(40.0F)
            .uncertainty(2.0F)
            .build()));
    public static final Item MANGROVE_BOW = registerItem("mangrove_bow", properties -> new MtsBowItem(MtsItemToolMaterials.MANGROVE_BOW, properties, new MtsBowItem.Attribute.Builder()
            .damage(2.5F)
            .chargeDuration(16.0F)
            .uncertainty(1.25F)
            .build()));
    public static final Item PALE_OAK_BOW = registerItem("pale_oak_bow", properties -> new MtsBowItem(MtsItemToolMaterials.PALE_OAK_BOW, properties, new MtsBowItem.Attribute.Builder()
            .damage(2.0F)
            .chargeDuration(20.0F)
            .uncertainty(1.0F)
            .build()));
    public static final Item SPRUCE_BOW = registerItem("spruce_bow", properties -> new MtsBowItem(MtsItemToolMaterials.SPRUCE_BOW, properties, new MtsBowItem.Attribute.Builder()
            .damage(1.5F)
            .chargeDuration(8.0F)
            .uncertainty(1.25F)
            .build()));

    public static final Item WITHER_BOW = registerItem("wither_bow", properties -> new WitherBowItem(MtsItemToolMaterials.STRONG_IRON, properties, new MtsBowItem.Attribute.Builder()
            .damage(3.5F)
            .chargeDuration(16.0F)
            .uncertainty(1.25F)
            .build()));

    public static final Item EMERALD_FORBIDDEN_WARBOW = registerItem("emerald_forbidden_warbow", properties -> new EmeraldForbiddenWarbowItem(MtsItemToolMaterials.STRONG_IRON,
            properties,
            new MtsBowItem.Attribute.Builder()
                    .damage(4.0F)
                    .chargeDuration(32.0F)
                    .uncertainty(0.75F)
                    .build()));

    // #################################################################################################################
    // #                                           CUSTOM WOODEN TOOLS                                                 #
    // #################################################################################################################
    public static final Item FRUIT_PICKER = registerItem("fruit_picker", FruitPickerItem::new);

    // #################################################################################################################
    // #                                          CUSTOM WOODEN WEAPONS                                                #
    // #################################################################################################################
    public static final Item ACACIA_AXE = registerItem("acacia_axe", properties -> new AxeItem(MtsItemToolMaterials.ACACIA, 6.0F, -3.2F, properties));
    public static final Item ACACIA_HOE = registerItem("acacia_hoe", properties -> new HoeItem(MtsItemToolMaterials.ACACIA, 0.0F, -3.0F, properties));
    public static final Item ACACIA_PICKAXE = registerItem("acacia_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.ACACIA, 1.0F, -2.8F)));
    public static final Item ACACIA_SHOVEL = registerItem("acacia_shovel", properties -> new Item(properties.shovel(MtsItemToolMaterials.ACACIA, 1.5F, -3.0F)));
    public static final Item ACACIA_SWORD = registerItem("acacia_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.ACACIA, 3.0F, -2.4F)));
    public static final Item ACACIA_SPEAR = registerItem("acacia_spear", properties -> new Item(properties.spear(MtsItemToolMaterials.ACACIA, 0.65F, 0.7F, 0.75F, 5.0F, 14.0F, 10.0F, 5.1F, 15.0F, 4.6F)));
    public static final Item ACACIA_CUDGEL = registerItem("acacia_cudgel", properties -> new CudgelItem(MtsItemToolMaterials.ACACIA, 1.5F, -3.0F, 1.0F, properties));
    public static final Item BIRCH_AXE = registerItem("birch_axe", properties -> new AxeItem(MtsItemToolMaterials.BIRCH, 6.0F, -3.2F, properties));
    public static final Item BIRCH_HOE = registerItem("birch_hoe", properties -> new HoeItem(MtsItemToolMaterials.BIRCH, 0.0F, -3.0F, properties));
    public static final Item BIRCH_PICKAXE = registerItem("birch_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.BIRCH, 1.0F, -2.8F)));
    public static final Item BIRCH_SHOVEL = registerItem("birch_shovel", properties -> new Item(properties.shovel(MtsItemToolMaterials.BIRCH, 1.5F, -3.0F)));
    public static final Item BIRCH_SWORD = registerItem("birch_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.BIRCH, 3.0F, -2.4F)));
    public static final Item BIRCH_SPEAR = registerItem("birch_spear", properties -> new Item(properties.spear(MtsItemToolMaterials.BIRCH, 0.65F, 0.7F, 0.75F, 5.0F, 14.0F, 10.0F, 5.1F, 15.0F, 4.6F)));
    public static final Item BIRCH_CUDGEL = registerItem("birch_cudgel", properties -> new CudgelItem(MtsItemToolMaterials.BIRCH, 1.0F, -1.0F, 1.0F, properties));
    public static final Item CHERRY_AXE = registerItem("cherry_axe", properties -> new AxeItem(MtsItemToolMaterials.CHERRY, 6.0F, -3.2F, properties));
    public static final Item CHERRY_HOE = registerItem("cherry_hoe", properties -> new HoeItem(MtsItemToolMaterials.CHERRY, 0.0F, -3.0F, properties));
    public static final Item CHERRY_PICKAXE = registerItem("cherry_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.CHERRY, 1.0F, -2.8F)));
    public static final Item CHERRY_SHOVEL = registerItem("cherry_shovel", properties -> new Item(properties.shovel(MtsItemToolMaterials.CHERRY, 1.5F, -3.0F)));
    public static final Item CHERRY_SWORD = registerItem("cherry_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.CHERRY, 3.0F, -2.4F)));
    public static final Item CHERRY_SPEAR = registerItem("cherry_spear", properties -> new Item(properties.spear(MtsItemToolMaterials.CHERRY, 0.65F, 0.7F, 0.75F, 5.0F, 14.0F, 10.0F, 5.1F, 15.0F, 4.6F)));
    public static final Item CHERRY_CUDGEL = registerItem("cherry_cudgel", properties -> new CudgelItem(MtsItemToolMaterials.CHERRY, 1.0F, -1.0F, 1.0F, properties));
    public static final Item DARK_OAK_AXE = registerItem("dark_oak_axe", properties -> new AxeItem(MtsItemToolMaterials.DARK_OAK, 6.0F, -3.2F, properties));
    public static final Item DARK_OAK_HOE = registerItem("dark_oak_hoe", properties -> new HoeItem(MtsItemToolMaterials.DARK_OAK, 0.0F, -3.0F, properties));
    public static final Item DARK_OAK_PICKAXE = registerItem("dark_oak_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.DARK_OAK, 1.0F, -2.8F)));
    public static final Item DARK_OAK_SHOVEL = registerItem("dark_oak_shovel", properties -> new Item(properties.shovel(MtsItemToolMaterials.DARK_OAK, 1.5F, -3.0F)));
    public static final Item DARK_OAK_SWORD = registerItem("dark_oak_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.DARK_OAK, 3.0F, -2.4F)));
    public static final Item DARK_OAK_SPEAR = registerItem("dark_oak_spear", properties -> new Item(properties.spear(MtsItemToolMaterials.DARK_OAK, 0.65F, 0.7F, 0.75F, 5.0F, 14.0F, 10.0F, 5.1F, 15.0F, 4.6F)));
    public static final Item DARK_OAK_CUDGEL = registerItem("dark_oak_cudgel", properties -> new CudgelItem(MtsItemToolMaterials.DARK_OAK, 1.0F, -1.0F, 1.0F, properties));
    public static final Item JUNGLE_AXE = registerItem("jungle_axe", properties -> new AxeItem(MtsItemToolMaterials.JUNGLE, 6.0F, -3.2F, properties));
    public static final Item JUNGLE_HOE = registerItem("jungle_hoe", properties -> new HoeItem(MtsItemToolMaterials.JUNGLE, 0.0F, -3.0F, properties));
    public static final Item JUNGLE_PICKAXE = registerItem("jungle_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.JUNGLE, 1.0F, -2.8F)));
    public static final Item JUNGLE_SHOVEL = registerItem("jungle_shovel", properties -> new Item(properties.shovel(MtsItemToolMaterials.JUNGLE, 1.5F, -3.0F)));
    public static final Item JUNGLE_SWORD = registerItem("jungle_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.JUNGLE, 3.0F, -2.4F)));
    public static final Item JUNGLE_SPEAR = registerItem("jungle_spear", properties -> new Item(properties.spear(MtsItemToolMaterials.JUNGLE, 0.65F, 0.7F, 0.75F, 5.0F, 14.0F, 10.0F, 5.1F, 15.0F, 4.6F)));
    public static final Item JUNGLE_CUDGEL = registerItem("jungle_cudgel", properties -> new CudgelItem(MtsItemToolMaterials.JUNGLE, 1.0F, -1.0F, 1.0F, properties));
    public static final Item MANGROVE_AXE = registerItem("mangrove_axe", properties -> new AxeItem(MtsItemToolMaterials.MANGROVE, 6.0F, -3.2F, properties));
    public static final Item MANGROVE_HOE = registerItem("mangrove_hoe", properties -> new HoeItem(MtsItemToolMaterials.MANGROVE, 0.0F, -3.0F, properties));
    public static final Item MANGROVE_PICKAXE = registerItem("mangrove_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.MANGROVE, 1.0F, -2.8F)));
    public static final Item MANGROVE_SHOVEL = registerItem("mangrove_shovel", properties -> new Item(properties.shovel(MtsItemToolMaterials.MANGROVE, 1.5F, -3.0F)));
    public static final Item MANGROVE_SWORD = registerItem("mangrove_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.MANGROVE, 3.0F, -2.4F)));
    public static final Item MANGROVE_SPEAR = registerItem("mangrove_spear", properties -> new Item(properties.spear(MtsItemToolMaterials.MANGROVE, 0.65F, 0.7F, 0.75F, 5.0F, 14.0F, 10.0F, 5.1F, 15.0F, 4.6F)));
    public static final Item MANGROVE_CUDGEL = registerItem("mangrove_cudgel", properties -> new CudgelItem(MtsItemToolMaterials.MANGROVE, 1.0F, -1.0F, 1.0F, properties));
    public static final Item OAK_CUDGEL = registerItem("oak_cudgel", properties -> new CudgelItem(ToolMaterial.WOOD, 1.0F, -1.0F, 1.0F, properties));
    public static final Item PALE_OAK_AXE = registerItem("pale_oak_axe", properties -> new AxeItem(MtsItemToolMaterials.PALE_OAK, 6.0F, -3.2F, properties));
    public static final Item PALE_OAK_HOE = registerItem("pale_oak_hoe", properties -> new HoeItem(MtsItemToolMaterials.PALE_OAK, 0.0F, -3.0F, properties));
    public static final Item PALE_OAK_PICKAXE = registerItem("pale_oak_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.PALE_OAK, 1.0F, -2.8F)));
    public static final Item PALE_OAK_SHOVEL = registerItem("pale_oak_shovel", properties -> new Item(properties.shovel(MtsItemToolMaterials.PALE_OAK, 1.5F, -3.0F)));
    public static final Item PALE_OAK_SWORD = registerItem("pale_oak_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.PALE_OAK, 3.0F, -2.4F)));
    public static final Item PALE_OAK_SPEAR = registerItem("pale_oak_spear", properties -> new Item(properties.spear(MtsItemToolMaterials.PALE_OAK, 0.65F, 0.7F, 0.75F, 5.0F, 14.0F, 10.0F, 5.1F, 15.0F, 4.6F)));
    public static final Item PALE_OAK_CUDGEL = registerItem("pale_oak_cudgel", properties -> new CudgelItem(MtsItemToolMaterials.PALE_OAK, 1.0F, -1.0F, 1.0F, properties));
    public static final Item SPRUCE_AXE = registerItem("spruce_axe", properties -> new AxeItem(MtsItemToolMaterials.SPRUCE, 6.0F, -3.2F, properties));
    public static final Item SPRUCE_HOE = registerItem("spruce_hoe", properties -> new HoeItem(MtsItemToolMaterials.SPRUCE, 0.0F, -3.0F, properties));
    public static final Item SPRUCE_PICKAXE = registerItem("spruce_pickaxe", properties -> new Item(properties.pickaxe(MtsItemToolMaterials.SPRUCE, 1.0F, -2.8F)));
    public static final Item SPRUCE_SHOVEL = registerItem("spruce_shovel", properties -> new Item(properties.shovel(MtsItemToolMaterials.SPRUCE, 1.5F, -3.0F)));
    public static final Item SPRUCE_SWORD = registerItem("spruce_sword", properties -> new Item(properties.sword(MtsItemToolMaterials.SPRUCE, 3.0F, -2.4F)));
    public static final Item SPRUCE_SPEAR = registerItem("spruce_spear", properties -> new Item(properties.spear(MtsItemToolMaterials.SPRUCE, 0.65F, 0.7F, 0.75F, 5.0F, 14.0F, 10.0F, 5.1F, 15.0F, 4.6F)));
    public static final Item SPRUCE_CUDGEL = registerItem("spruce_cudgel", properties -> new CudgelItem(MtsItemToolMaterials.SPRUCE, 1.0F, -1.0F, 1.0F, properties));

    public static final Item TEST_LONG_STICK = registerItem("animation_test_long_stick", properties -> new AnimationTestItem(MtsItemToolMaterials.OAK, 1.0F, -1.0F, 1.0F, properties));
    public static final Item STRONG_IRON_LONG_SHARP_KNIFE = registerItem("iron_long_knife", properties -> new StrongIronLongSharpKnifeItem(properties.sword(MtsItemToolMaterials.STRONG_IRON, 3.5f, -2.2f)));
    public static final Item STRONG_IRON_ZEN_STAFF = registerItem("strong_iron_zen_staff", properties -> new Item(properties.spear(MtsItemToolMaterials.STRONG_IRON, 0.95F, 0.95F, 0.6F, 2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F)));
    public static final Item STRONG_IRON_DOUBLE_BLADE = registerItem("strong_iron_double_blade", properties -> new Item(properties.sword(MtsItemToolMaterials.STRONG_IRON, 3.3f, -2.0f)));

    public static final Item STRONG_DIAMOND_BATTLE_AXE = registerItem("diamond_battle_axe", properties -> new Item(properties.sword(MtsItemToolMaterials.STRONG_DIAMOND, 5.5f, -3.5f)));
    public static final Item STRONG_DIAMOND_CROP = registerItem("strong_diamond_chop", properties -> new Item(properties.sword(MtsItemToolMaterials.STRONG_DIAMOND, 5.75f, -3.75f)));
    public static final Item STRONG_DIAMOND_VILLAGER_SOLIDER_AXE = registerItem("strong_diamond_villager_soldier_axe", properties -> new AxeItem(MtsItemToolMaterials.STRONG_DIAMOND, 5.5f, -3.5f, properties));

    public static final Item STRONG_AMETHYST_LONG_KNIFE = registerItem("amethyst_long_knife", properties -> new Item(properties.sword(MtsItemToolMaterials.STRONG_AMETHYST, 3.5f, -2.2f)));

    public static final Item STRONG_IRON_BIG_MACE = registerItem("strong_iron_big_mace", properties -> new StrongIronBigMaceItem(MtsItemToolMaterials.STRONG_IRON, 3.5F, -3.0F, 1.0F, properties));

    // #################################################################################################################
    // #                                        SUPER CRAFTER INGREDIENTS                                              #
    // #################################################################################################################
    public static final Item STRONG_IRON_PRESSED_PLATE = registerItem("strong_iron_pressed_plate", Item::new);
    public static final Item STRONG_IRON_ZEN_STAFF_STAGE_TWO = registerItem("zen_staff_iron_head_stage_two", Item::new);
    public static final Item STRONG_IRON_ZEN_STAFF_STAGE_THREE = registerItem("zen_staff_iron_head_stage_three", Item::new);
    public static final Item STRONG_DIAMOND_PRESSED_PLATE = registerItem("strong_diamond_pressed_plate", Item::new);
    public static final Item STRONG_DIAMOND_VILLAGER_SOLDER_AXE_HEAD_STAGE_TWO = registerItem("axe_diamond_design_001_head_stage_two", Item::new);
    public static final Item STRONG_DIAMOND_VILLAGER_SOLDER_AXE_HEAD_STAGE_THREE = registerItem("axe_diamond_design_001_head_stage_three", Item::new);

    // #################################################################################################################
    // #                                                SPAWN EGGS                                                     #
    // #################################################################################################################
    public static final Item BROWN_BEAR_SPAWN_EGG = registerItem("brown_bear_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.BROWN_BEAR)));
    public static final Item ACACIANIA_SPAWN_EGG = registerItem("acaciania_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.ACACIANIA).rarity(Rarity.EPIC)));
    public static final Item BIRCHIA_SPAWN_EGG = registerItem("birchia_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.BIRCHIA).rarity(Rarity.EPIC)));
    public static final Item CHERRINIA_SPAWN_EGG = registerItem("cherrinia_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.CHERRINIA).rarity(Rarity.EPIC)));
    public static final Item DENSE_OAKIE_SPAWN_EGG = registerItem("dense_oakie_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.DENSE_OAKIE).rarity(Rarity.EPIC)));
    public static final Item JUNMI_SPAWN_EGG = registerItem("junmi_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.JUNMI).rarity(Rarity.EPIC)));
    public static final Item MANGROLINO_SPAWN_EGG = registerItem("mangrolino_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.MANGROLINO).rarity(Rarity.EPIC)));
    public static final Item OAKIE_SPAWN_EGG = registerItem("oakie_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.OAKIE).rarity(Rarity.EPIC)));
    public static final Item OAKIE_HEALING_BALL_SPAWN_EGG = registerItem("oakie_healing_ball_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.OAKIE_HEALING_BALL).rarity(Rarity.EPIC)));
    public static final Item LIGHT_OAKIE_SPAWN_EGG = registerItem("light_oakie_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.LIGHT_OAKIE).rarity(Rarity.EPIC)));
    public static final Item SPRUCIA_SPAWN_EGG = registerItem("sprucia_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.SPRUCIA).rarity(Rarity.EPIC)));

    public static final Item WITHER_SKELETON_ARCHER_SPAWN_EGG = registerItem("wither_skeleton_archer_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(MtsEntityTypes.WITHER_SKELETON_ARCHER)));

    /**
     * Gets the resource key of the mod item.
     *
     * @param item mod item.
     * @return the resource key of the mod item.
     */
    public static ResourceKey<Item> getResourceKey(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    /**
     * Helper method when we register every new mod item to vanilla Minecraft. Obviously, this method returns an
     * {@link Item}. We first calls the {@link Registry#register(Registry, Identifier, Object)} to register our item
     * into core project, so Fabric can add this item into Minecraft.
     * <p>{@link Registry#register(Registry, Identifier, Object)} receives three parameters. The first one is
     * {@link Registry}, which in this case is a {@link net.minecraft.core.DefaultedRegistry} called ITEM. This defines
     * the type of registry that we want to register. The second parameter is an {@link Identifier}. We call the
     * {@link Identifier#fromNamespaceAndPath(String, String)} method, which first check the validity of namespace
     * (mod_id), and the name of the item. If both of them are valid, we create a new {@link Identifier} that consists
     * the mod id and name of our mod item. The third parameter is the value of the type parameter {@code T}, which
     * {@code T extends V}. The type parameter, in this case, of the {@link Registry} is {@link Item}, so
     * <pre>{@code Function<Item.Properties, Item> function}</pre> must returns the {@link Item}/subclasses of
     * {@link Item}.</p>
     * <p>In the function.apply(), we first create a new instance of {@link Item.Properties} and then immediately set
     * the id of it. The {@link Item.Properties#setId(ResourceKey)} receives a {@link ResourceKey}. At the same time,
     * we create a new resource key by calling the {@link ResourceKey#create(ResourceKey, Identifier)}. The first
     * parameter {@link ResourceKey#create(ResourceKey, Identifier)} is a resource key with type parameter that
     * extends {@link Registry}. The second parameter of it method is an Identifier, which we had done previously.</p>
     *
     * @param name     of the mod item to be registered.
     * @param function a functional interface that applies, in this case, function to {@link Item.Properties}, which
     *                 returns {@link Item}.
     * @return the registered Item.
     */
    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        Identifier id = Constants.modId(name);
        ResourceKey<Item> resourceKey = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(
                BuiltInRegistries.ITEM, id,
                function.apply(new Item.Properties().setId(resourceKey))
        );
    }

    public static Item registerBlock(String name, Block block, BiFunction<Block, Item.Properties, Item> itemFactory) {
        return registerItem(name, properties -> itemFactory.apply(block, properties.useBlockDescriptionPrefix().requiredFeatures(block.requiredFeatures())));
    }

    public static Item registerBlock(String name, Block block, UnaryOperator<Item.Properties> propertiesFunction) {
        return registerBlock(name, block, (b, p) -> new BlockItem(b, propertiesFunction.apply(p)));
    }

    private static void appendConditionalTooltip(Consumer<Component> builder, boolean condition, Function<Boolean, Component[]> factory) {
        for (Component component : factory.apply(condition)) {
            builder.accept(component);
        }
    }

    /**
     * Registers all mod items to vanilla Minecraft.
     */
    public static void register() {
        MtsLogger.info("MTS Items");

        // put the items to the creative mode tab -> ingredients tab.
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(RAW_STRONG_AMETHYST);
            fabricCreativeModeTabOutput.accept(RAW_STRONG_DIAMOND);
            fabricCreativeModeTabOutput.accept(RAW_STRONG_EMERALD);
            fabricCreativeModeTabOutput.accept(RAW_STRONG_RUBY);
            fabricCreativeModeTabOutput.accept(RAW_STRONG_TOPAZ);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_INGOT);
            fabricCreativeModeTabOutput.accept(STRONG_DIAMOND);
            fabricCreativeModeTabOutput.accept(STRONG_DIAMOND_INGOT);
            fabricCreativeModeTabOutput.accept(STRONG_EMERALD);
            fabricCreativeModeTabOutput.accept(STRONG_EMERALD_INGOT);
            fabricCreativeModeTabOutput.accept(STRONG_GOLD);
            fabricCreativeModeTabOutput.accept(STRONG_GOLD_INGOT);
            fabricCreativeModeTabOutput.accept(STRONG_IRON);
            fabricCreativeModeTabOutput.accept(STRONG_IRON_INGOT);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_INGOT);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_INGOT);
            fabricCreativeModeTabOutput.accept(RARE_UPGRADE_SCROLL_STAGE_ONE);
            fabricCreativeModeTabOutput.accept(RARE_UPGRADE_SCROLL_STAGE_TWO);
            fabricCreativeModeTabOutput.accept(RARE_UPGRADE_SCROLL_STAGE_THREE);
            fabricCreativeModeTabOutput.accept(EPIC_UPGRADE_SCROLL_STAGE_ONE);
            fabricCreativeModeTabOutput.accept(EPIC_UPGRADE_SCROLL_STAGE_TWO);
            fabricCreativeModeTabOutput.accept(EPIC_UPGRADE_SCROLL_STAGE_THREE);
            fabricCreativeModeTabOutput.accept(EPIC_UPGRADE_SCROLL_STAGE_FOUR);
            fabricCreativeModeTabOutput.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_ONE);
            fabricCreativeModeTabOutput.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_TWO);
            fabricCreativeModeTabOutput.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_THREE);
            fabricCreativeModeTabOutput.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_FOUR);
            fabricCreativeModeTabOutput.accept(LEGENDARY_UPGRADE_SCROLL_STAGE_FIVE);
            fabricCreativeModeTabOutput.accept(STRONG_DIAMOND_PRESSED_PLATE);
            fabricCreativeModeTabOutput.accept(STRONG_IRON_PRESSED_PLATE);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(ACACIA_AXE);
            fabricCreativeModeTabOutput.accept(ACACIA_SWORD);
            fabricCreativeModeTabOutput.accept(ACACIA_SPEAR);
            fabricCreativeModeTabOutput.accept(ACACIA_CUDGEL);
            fabricCreativeModeTabOutput.accept(BIRCH_AXE);
            fabricCreativeModeTabOutput.accept(BIRCH_SWORD);
            fabricCreativeModeTabOutput.accept(BIRCH_SPEAR);
            fabricCreativeModeTabOutput.accept(BIRCH_CUDGEL);
            fabricCreativeModeTabOutput.accept(CHERRY_AXE);
            fabricCreativeModeTabOutput.accept(CHERRY_SWORD);
            fabricCreativeModeTabOutput.accept(CHERRY_SPEAR);
            fabricCreativeModeTabOutput.accept(CHERRY_CUDGEL);
            fabricCreativeModeTabOutput.accept(DARK_OAK_AXE);
            fabricCreativeModeTabOutput.accept(DARK_OAK_SWORD);
            fabricCreativeModeTabOutput.accept(DARK_OAK_SPEAR);
            fabricCreativeModeTabOutput.accept(DARK_OAK_CUDGEL);
            fabricCreativeModeTabOutput.accept(JUNGLE_AXE);
            fabricCreativeModeTabOutput.accept(JUNGLE_SWORD);
            fabricCreativeModeTabOutput.accept(JUNGLE_SPEAR);
            fabricCreativeModeTabOutput.accept(JUNGLE_CUDGEL);
            fabricCreativeModeTabOutput.accept(MANGROVE_AXE);
            fabricCreativeModeTabOutput.accept(MANGROVE_SWORD);
            fabricCreativeModeTabOutput.accept(MANGROVE_SPEAR);
            fabricCreativeModeTabOutput.accept(MANGROVE_CUDGEL);
            fabricCreativeModeTabOutput.accept(OAK_CUDGEL);
            fabricCreativeModeTabOutput.accept(PALE_OAK_AXE);
            fabricCreativeModeTabOutput.accept(PALE_OAK_SWORD);
            fabricCreativeModeTabOutput.accept(PALE_OAK_SPEAR);
            fabricCreativeModeTabOutput.accept(PALE_OAK_CUDGEL);

            fabricCreativeModeTabOutput.accept(SPRUCE_AXE);
            fabricCreativeModeTabOutput.accept(SPRUCE_SWORD);
            fabricCreativeModeTabOutput.accept(SPRUCE_SPEAR);
            fabricCreativeModeTabOutput.accept(SPRUCE_CUDGEL);
            fabricCreativeModeTabOutput.accept(EMERALD_SWORD);
            fabricCreativeModeTabOutput.accept(EMERALD_SPEAR);
            fabricCreativeModeTabOutput.accept(EMERALD_AXE);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_SWORD);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_SPEAR);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_AXE);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_SWORD);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_SPEAR);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_AXE);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_SWORD);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_SPEAR);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_AXE);

            fabricCreativeModeTabOutput.accept(EMERALD_HELMET);
            fabricCreativeModeTabOutput.accept(EMERALD_CHESTPLATE);
            fabricCreativeModeTabOutput.accept(EMERALD_LEGGINGS);
            fabricCreativeModeTabOutput.accept(EMERALD_BOOTS);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_HELMET);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_CHESTPLATE);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_LEGGINGS);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_BOOTS);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_HELMET);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_CHESTPLATE);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_LEGGINGS);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_BOOTS);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_HELMET);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_CHESTPLATE);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_LEGGINGS);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_BOOTS);

            fabricCreativeModeTabOutput.accept(ACACIA_BOW);
            fabricCreativeModeTabOutput.accept(BIRCH_BOW);
            fabricCreativeModeTabOutput.accept(CHERRY_BOW);
            fabricCreativeModeTabOutput.accept(DARK_OAK_BOW);
            fabricCreativeModeTabOutput.accept(JUNGLE_BOW);
            fabricCreativeModeTabOutput.accept(MANGROVE_BOW);
            fabricCreativeModeTabOutput.accept(PALE_OAK_BOW);
            fabricCreativeModeTabOutput.accept(SPRUCE_BOW);
            fabricCreativeModeTabOutput.accept(WITHER_BOW);
            fabricCreativeModeTabOutput.accept(EMERALD_FORBIDDEN_WARBOW);

            fabricCreativeModeTabOutput.accept(STRONG_IRON_LONG_SHARP_KNIFE);
            fabricCreativeModeTabOutput.accept(STRONG_IRON_ZEN_STAFF);
            fabricCreativeModeTabOutput.accept(STRONG_IRON_DOUBLE_BLADE);
            fabricCreativeModeTabOutput.accept(STRONG_DIAMOND_BATTLE_AXE);
            fabricCreativeModeTabOutput.accept(STRONG_DIAMOND_CROP);
            fabricCreativeModeTabOutput.accept(STRONG_DIAMOND_VILLAGER_SOLIDER_AXE);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_LONG_KNIFE);
            fabricCreativeModeTabOutput.accept(STRONG_IRON_BIG_MACE);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(ACACIA_AXE);
            fabricCreativeModeTabOutput.accept(ACACIA_HOE);
            fabricCreativeModeTabOutput.accept(ACACIA_PICKAXE);
            fabricCreativeModeTabOutput.accept(ACACIA_SHOVEL);
            fabricCreativeModeTabOutput.accept(BIRCH_AXE);
            fabricCreativeModeTabOutput.accept(BIRCH_HOE);
            fabricCreativeModeTabOutput.accept(BIRCH_PICKAXE);
            fabricCreativeModeTabOutput.accept(BIRCH_SHOVEL);
            fabricCreativeModeTabOutput.accept(CHERRY_AXE);
            fabricCreativeModeTabOutput.accept(CHERRY_HOE);
            fabricCreativeModeTabOutput.accept(CHERRY_PICKAXE);
            fabricCreativeModeTabOutput.accept(CHERRY_SHOVEL);
            fabricCreativeModeTabOutput.accept(DARK_OAK_AXE);
            fabricCreativeModeTabOutput.accept(DARK_OAK_HOE);
            fabricCreativeModeTabOutput.accept(DARK_OAK_PICKAXE);
            fabricCreativeModeTabOutput.accept(DARK_OAK_SHOVEL);
            fabricCreativeModeTabOutput.accept(JUNGLE_AXE);
            fabricCreativeModeTabOutput.accept(JUNGLE_HOE);
            fabricCreativeModeTabOutput.accept(JUNGLE_PICKAXE);
            fabricCreativeModeTabOutput.accept(JUNGLE_SHOVEL);
            fabricCreativeModeTabOutput.accept(MANGROVE_AXE);
            fabricCreativeModeTabOutput.accept(MANGROVE_HOE);
            fabricCreativeModeTabOutput.accept(MANGROVE_PICKAXE);
            fabricCreativeModeTabOutput.accept(MANGROVE_SHOVEL);
            fabricCreativeModeTabOutput.accept(PALE_OAK_AXE);
            fabricCreativeModeTabOutput.accept(PALE_OAK_HOE);
            fabricCreativeModeTabOutput.accept(PALE_OAK_PICKAXE);
            fabricCreativeModeTabOutput.accept(PALE_OAK_SHOVEL);
            fabricCreativeModeTabOutput.accept(SPRUCE_AXE);
            fabricCreativeModeTabOutput.accept(SPRUCE_HOE);
            fabricCreativeModeTabOutput.accept(SPRUCE_PICKAXE);
            fabricCreativeModeTabOutput.accept(SPRUCE_SHOVEL);
            fabricCreativeModeTabOutput.accept(EMERALD_AXE);
            fabricCreativeModeTabOutput.accept(EMERALD_HOE);
            fabricCreativeModeTabOutput.accept(EMERALD_PICKAXE);
            fabricCreativeModeTabOutput.accept(EMERALD_SHOVEL);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_AXE);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_HOE);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_PICKAXE);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_SHOVEL);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_AXE);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_HOE);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_PICKAXE);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_SHOVEL);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_AXE);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_HOE);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_PICKAXE);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_SHOVEL);
            fabricCreativeModeTabOutput.accept(FRUIT_PICKER);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_BOAT);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_CHEST_BOAT);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(COMPRESSED_WOOD);
            fabricCreativeModeTabOutput.accept(STRIPPED_COMPRESSED_WOOD);
            fabricCreativeModeTabOutput.accept(COMPRESSED_WOOD_LOG);
            fabricCreativeModeTabOutput.accept(STRIPPED_COMPRESSED_WOOD_LOG);
            fabricCreativeModeTabOutput.accept(COMPRESSED_WOOD_PLANKS);
            fabricCreativeModeTabOutput.accept(COMPRESSED_WOOD_FENCE);
            fabricCreativeModeTabOutput.accept(COMPRESSED_WOOD_FENCE_GATE);

            fabricCreativeModeTabOutput.accept(LEMON_TREE_WOOD);
            fabricCreativeModeTabOutput.accept(LEMON_TREE_LOG);
            fabricCreativeModeTabOutput.accept(STRIPPED_LEMON_TREE_WOOD);
            fabricCreativeModeTabOutput.accept(STRIPPED_LEMON_TREE_LOG);
            fabricCreativeModeTabOutput.accept(LEMON_TREE_PLANKS);
            fabricCreativeModeTabOutput.accept(LEMON_TREE_LEAVES);

            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_WOOD);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_LOG);
            fabricCreativeModeTabOutput.accept(STRIPPED_ANCIENT_OAK_WOOD);
            fabricCreativeModeTabOutput.accept(STRIPPED_ANCIENT_OAK_LOG);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_PLANKS);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_LEAVES);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_FENCE);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_FENCE_GATE);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_SLAB);
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_STAIRS);

            fabricCreativeModeTabOutput.accept(STRONG_IRON_BLOCK);
            fabricCreativeModeTabOutput.accept(STRONG_GOLD_BLOCK);
            fabricCreativeModeTabOutput.accept(STRONG_EMERALD_BLOCK);
            fabricCreativeModeTabOutput.accept(STRONG_DIAMOND_BLOCK);
            fabricCreativeModeTabOutput.accept(STRONG_TOPAZ_BLOCK);
            fabricCreativeModeTabOutput.accept(STRONG_RUBY_BLOCK);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_BLOCK);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_FENCE);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_FENCE_GATE);
            fabricCreativeModeTabOutput.accept(STRONG_AMETHYST_WALL);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(COMPRESSED_WOOD);
            fabricCreativeModeTabOutput.accept(STRIPPED_COMPRESSED_WOOD);
            fabricCreativeModeTabOutput.accept(COMPRESSED_WOOD_LOG);
            fabricCreativeModeTabOutput.accept(STRIPPED_COMPRESSED_WOOD_LOG);

            fabricCreativeModeTabOutput.accept(ACACIA_STICK);
            fabricCreativeModeTabOutput.accept(BIRCH_STICK);
            fabricCreativeModeTabOutput.accept(CHERRY_STICK);
            fabricCreativeModeTabOutput.accept(DARK_OAK_STICK);
            fabricCreativeModeTabOutput.accept(JUNGLE_STICK);
            fabricCreativeModeTabOutput.accept(MANGROVE_STICK);
            fabricCreativeModeTabOutput.accept(PALE_OAK_STICK);
            fabricCreativeModeTabOutput.accept(SPRUCE_STICK);

            fabricCreativeModeTabOutput.accept(STRAWBERRY_SEEDS);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(STRAWBERRY);
            fabricCreativeModeTabOutput.accept(RAW_STRAWBERRY);
            fabricCreativeModeTabOutput.accept(BLUEBERRY);
            fabricCreativeModeTabOutput.accept(RAW_BLUEBERRY);
            fabricCreativeModeTabOutput.accept(LEMON);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(BROWN_BEAR_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(ACACIANIA_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(BIRCHIA_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(CHERRINIA_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(DENSE_OAKIE_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(JUNMI_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(MANGROLINO_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(OAKIE_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(OAKIE_HEALING_BALL_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(LIGHT_OAKIE_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(SPRUCIA_SPAWN_EGG);
            fabricCreativeModeTabOutput.accept(WITHER_SKELETON_ARCHER_SPAWN_EGG);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(ANCIENT_OAK_SIGN);
        });
    }

    private MtsItems() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
