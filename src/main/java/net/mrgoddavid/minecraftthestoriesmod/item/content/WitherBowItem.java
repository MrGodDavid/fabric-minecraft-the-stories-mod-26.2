package net.mrgoddavid.minecraftthestoriesmod.item.content;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail.MtsProjectileTrailWeapon;
import net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction.MtsTippedBow;
import net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction.MtsBowItem;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 12/23/2026
 */
public class WitherBowItem extends MtsBowItem implements MtsTippedBow, MtsProjectileTrailWeapon {

    public WitherBowItem(ToolMaterial toolMaterial, Properties properties, Attribute attribute) {
        super(toolMaterial, properties, attribute);
    }

    @Override
    protected @NonNull Projectile createProjectile(Level level, LivingEntity shooter, ItemStack weapon, ItemStack projectile, boolean isCrit) {
        Projectile proj = super.createProjectile(level, shooter, weapon, projectile, isCrit);
        if (proj instanceof AbstractArrow abstractArrow) {
            if (MathUtils.probability(0.4F)) {
                abstractArrow.igniteForSeconds(100.0F);
            }
            return this.setArrowMobEffect(level, abstractArrow);
        }
        return proj;
    }

    @Override
    public Holder<MobEffect> getArrowMobEffect() {
        return MobEffects.WITHER;
    }

    @Override
    public int getTrailColor(ItemStack stack) {
        return MathUtils.rgbToColor(171, 8, 212);
    }
}
