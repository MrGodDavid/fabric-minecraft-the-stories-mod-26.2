package net.mrgoddavid.minecraftthestoriesmod.advancement_trigger.content;

import net.mrgoddavid.minecraftthestoriesmod.advancement_trigger.AbstractHasMobEffectTrigger;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;

/**
 * @author Mr. GodDavid
 * @since 10/11/2026
 */
public class HasPublicEnemyEffectTrigger extends AbstractHasMobEffectTrigger {

    public HasPublicEnemyEffectTrigger() {
        super(MtsMobEffects.PUBLIC_ENEMY);
    }
}
