package net.mrgoddavid.minecraftthestoriesmod.mixin.client.render;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.mrgoddavid.minecraftthestoriesmod.client.render.EnticingRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/**
 * @author Mr. GodDavid
 * @since 12/13/2026
 */
@Mixin(LivingEntityRenderState.class)
public abstract class LivingEntityRenderStateMixin implements EnticingRenderState {

    @Unique
    private boolean enticing;

    @Override
    public void mts$setEnticing(boolean enticing) {
        this.enticing = enticing;
    }

    @Override
    public boolean mts$hasEnticing() {
        return this.enticing;
    }
}
