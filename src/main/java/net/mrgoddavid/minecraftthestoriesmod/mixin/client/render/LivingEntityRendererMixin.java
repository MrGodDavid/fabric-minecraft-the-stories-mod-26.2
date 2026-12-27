package net.mrgoddavid.minecraftthestoriesmod.mixin.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.mrgoddavid.minecraftthestoriesmod.client.render.EnticingRenderState;
import net.mrgoddavid.minecraftthestoriesmod.client.render.healthbar.HealthBarRenderState;
import net.mrgoddavid.minecraftthestoriesmod.client.render.healthbar.HealthBarRenderer;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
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

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL"))
    private void mts$extractHealthData(T entity, S state, float partialTicks, CallbackInfo ci) {
        if (state instanceof HealthBarRenderState healthBarRenderState) {
            healthBarRenderState.mts$setMaxHealth(entity.getMaxHealth());
            healthBarRenderState.mts$setCurrentHealth(entity.getHealth());
        }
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

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At("TAIL"))
    private void mts$renderHealthBar(S state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci) {
        HealthBarRenderer.render(state, poseStack, submitNodeCollector, camera);
    }
}
