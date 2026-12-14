package net.mrgoddavid.minecraftthestoriesmod.recipe.potion;

import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItems;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.world.potion.MtsPotions;

/**
 * @author Mr. GodDavid
 * @since 12/11/2026
 */
public final class MtsPotionRecipes {

    public static void register() {
        MtsLogger.info("Custom Potion Recipes");

        FabricPotionBrewingBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.AWKWARD, Ingredient.of(MtsItems.STRONG_AMETHYST), MtsPotions.PUBLIC_ENEMY_POTION);
            builder.registerPotionRecipe(Potions.AWKWARD, Ingredient.of(Items.ALLIUM), MtsPotions.ENTICING_POTION);
        });
    }
}
