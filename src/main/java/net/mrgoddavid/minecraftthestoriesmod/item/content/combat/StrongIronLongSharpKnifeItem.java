package net.mrgoddavid.minecraftthestoriesmod.item.content.combat;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.mrgoddavid.minecraftthestoriesmod.client.model.effects.MtsPlayerAnimationHandlers;

/**
 * @author Mr. GodDavid
 * @since 12/4/2026
 */
public class StrongIronLongSharpKnifeItem extends Item {

    public StrongIronLongSharpKnifeItem(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);
        if (attacker instanceof Player player) {
            MtsPlayerAnimationHandlers.STRONG_IRON_LONG_SHARP_KNIFE_SWING.startIfNotPlaying(player);
        }
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        MtsPlayerAnimationHandlers.STRONG_IRON_LONG_SHARP_KNIFE_SWING.startIfNotPlaying(player);
        return super.use(level, player, hand);
    }
}
