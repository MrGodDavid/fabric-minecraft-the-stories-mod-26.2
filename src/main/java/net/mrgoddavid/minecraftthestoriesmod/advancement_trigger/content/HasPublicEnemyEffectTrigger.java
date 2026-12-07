package net.mrgoddavid.minecraftthestoriesmod.advancement_trigger.content;

import net.mrgoddavid.minecraftthestoriesmod.advancement_trigger.AbstractHasMobEffectTrigger;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsEffects;

/**
 * @author Mr. GodDavid
 * @since 10/11/2026
 */
public class HasPublicEnemyEffectTrigger extends AbstractHasMobEffectTrigger {

    public HasPublicEnemyEffectTrigger() {
        super(MtsEffects.PUBLIC_ENEMY);
    }
}
