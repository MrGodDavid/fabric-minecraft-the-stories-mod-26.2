package net.mrgoddavid.minecraftthestoriesmod.mixin.client.render;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.mrgoddavid.minecraftthestoriesmod.client.render.EnticingRenderState;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author Mr. GodDavid
 * @since 12/13/2026
 */
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> {

    @Unique
    private static final int PURPLE_TINT = MathUtils.argbToColor(178, 185, 68, 194);

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL"))
    private void mts$extractEnticing(T entity, S state, float partialTicks, CallbackInfo ci) {
        ((EnticingRenderState) state).mts$setEnticing(entity.hasEffect(MtsMobEffects.ENTICING_OF_CHERRINIA));
    }

    @Inject(method = "getModelTint", at = @At("RETURN"), cancellable = true)
    private void mts$enticingModelTint(S state, CallbackInfoReturnable<Integer> cir) {
        if (state instanceof EnticingRenderState enticingRenderState && enticingRenderState.mts$hasEnticing()) {
            cir.setReturnValue(0xFFB060FF);
        }
    }

}
