package net.mrgoddavid.minecraftthestoriesmod.item.content;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail.MtsProjectileTrailWeapon;
import net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction.MtsBowItem;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;

/**
 * @author Mr. GodDavid
 * @since 12/26/2026
 */
public class EmeraldForbiddenWarbowItem extends MtsBowItem implements MtsProjectileTrailWeapon {

    public EmeraldForbiddenWarbowItem(ToolMaterial toolMaterial, Properties properties, Attribute attribute) {
        super(toolMaterial, properties, attribute);
    }

    @Override
    public int getTrailColor(ItemStack stack) {
        return MathUtils.rgbToColor(44, 216, 58);
    }
}
