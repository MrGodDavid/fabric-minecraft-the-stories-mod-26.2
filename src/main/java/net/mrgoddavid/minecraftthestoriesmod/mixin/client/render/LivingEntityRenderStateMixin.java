package net.mrgoddavid.minecraftthestoriesmod.mixin.client.render;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.mrgoddavid.minecraftthestoriesmod.client.render.EnticingRenderState;
import net.mrgoddavid.minecraftthestoriesmod.client.render.healthbar.HealthBarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/**
 * @author Mr. GodDavid
 * @since 12/13/2026
 */
@Mixin(LivingEntityRenderState.class)
public class LivingEntityRenderStateMixin implements EnticingRenderState, HealthBarRenderState {

    @Unique
    private boolean enticing;
    @Unique
    private float maxHealth;
    @Unique
    private float currentHealth;

    @Override
    public void mts$setEnticing(boolean enticing) {
        this.enticing = enticing;
    }

    @Override
    public boolean mts$hasEnticing() {
        return this.enticing;
    }

    @Override
    public float mts$getMaxHealth() {
        return this.maxHealth;
    }

    @Override
    public float mts$getCurrentHealth() {
        return this.currentHealth;
    }

    @Override
    public void mts$setMaxHealth(float maxHealth) {
        this.maxHealth = maxHealth;
    }

    @Override
    public void mts$setCurrentHealth(float health) {
        this.currentHealth = health;
    }
}
