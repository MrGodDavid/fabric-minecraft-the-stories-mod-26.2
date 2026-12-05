package net.mrgoddavid.minecraftthestoriesmod.item.content.combat;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.mrgoddavid.minecraftthestoriesmod.client.model.effects.MtsPlayerAnimationHandlers;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 11/29/2026
 */
public class StrongIronBigMaceItem extends CudgelItem {

    public StrongIronBigMaceItem(ToolMaterial toolMaterial, float attackDamageBaseline, float attackSpeedBaseline, float knockBack, Properties properties) {
        super(toolMaterial, attackDamageBaseline, attackSpeedBaseline, knockBack, properties);
    }

    @Override
    public void hurtEnemy(@NonNull ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);
        if (attacker instanceof Player player) {
            MtsPlayerAnimationHandlers.STRONG_IRON_BIG_MACE_SWING.start(player);
        }
    }
}
