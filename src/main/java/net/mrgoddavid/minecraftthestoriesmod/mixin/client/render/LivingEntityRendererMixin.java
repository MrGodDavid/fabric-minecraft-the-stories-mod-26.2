package net.mrgoddavid.minecraftthestoriesmod.mixin.client.render;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.mrgoddavid.minecraftthestoriesmod.client.render.EnticingRenderState;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author Mr. GodDavid
 * @since 12/13/2026
 */
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> {

    @Unique
    private static final int PURPLE_TINT = MathUtils.argbToColor(178, 185, 68, 194);

    @Shadow
    public abstract Identifier getTextureLocation(S state);

    @Shadow
    protected abstract int getModelTint(S state);

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL"))
    private void mts$extractEnticing(T entity, S state, float partialTicks, CallbackInfo ci) {
        boolean active = entity.hasEffect(MtsMobEffects.ENTICING_OF_CHERRINIA);
        ((EnticingRenderState) state).mts$setEnticing(active);
    }

    @Redirect(
            method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;getModelTint(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;)I"
            )
    )
    private int mts$redirectModelTint(LivingEntityRenderer<T, S, M> instance, S state) {
        if (((EnticingRenderState) state).mts$hasEnticing()) {
            return PURPLE_TINT;
        }
        return this.getModelTint(state);
    }
}
