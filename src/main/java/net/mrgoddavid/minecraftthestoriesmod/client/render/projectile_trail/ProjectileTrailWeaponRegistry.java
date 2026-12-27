package net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;

/**
 * @author Mr. GodDavid
 * @since 12/25/2026
 */
public final class ProjectileTrailWeaponRegistry {

    private static final int DEFAULT_COLOR = MathUtils.rgbToColor(255, 255, 255);

    public static int getHeldWeaponTrailColor(Player player) {
        int color = ProjectileTrailWeaponRegistry.getTrailColor(player.getMainHandItem());
        if (color != -1) return color;
        return ProjectileTrailWeaponRegistry.getTrailColor(player.getOffhandItem());
    }

    private static int getTrailColor(ItemStack stack) {
        if (stack.isEmpty()) return -1;
        Item item = stack.getItem();
        if (item instanceof MtsProjectileTrailWeapon weapon) {
            return weapon.getTrailColor(stack);
        }
        if (item instanceof ProjectileWeaponItem) {
            return DEFAULT_COLOR;
        }
        return -1;
    }
}
