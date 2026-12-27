package net.mrgoddavid.minecraftthestoriesmod.block.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import net.mrgoddavid.minecraftthestoriesmod.block.content.OreCompressorBlock;
import net.mrgoddavid.minecraftthestoriesmod.block.model.OreCompressorFreewheelModel;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.OreCompressorBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import org.jspecify.annotations.Nullable;

/**
 * @author Mr. GodDavid
 * @since 8/28/2026
 */
public class OreCompressorBlockRenderer implements BlockEntityRenderer<OreCompressorBlockEntity, OreCompressorBlockRenderState> {

    public static final Identifier TEXTURE =Constants.modId("textures/block/ore_compressor_3d_texture.png");

    private final OreCompressorFreewheelModel freewheelModel;

    public OreCompressorBlockRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(MtsEntityModelLayers.ORE_COMPRESSOR);
        this.freewheelModel = new OreCompressorFreewheelModel(root);
    }

    @Override
    public OreCompressorBlockRenderState createRenderState() {
        return new OreCompressorBlockRenderState();
    }

    @Override
    public void extractRenderState(OreCompressorBlockEntity blockEntity, OreCompressorBlockRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        if (blockEntity.hasLevel()) {
            state.isCompressing = blockEntity.isCompressing();
            state.animationTime = ((blockEntity.getLevel().getGameTime() + partialTicks) % 20.0f) / 20.0f;
            state.angleCorrection = blockEntity.getBlockState().getValue(OreCompressorBlock.FREEWHEEL_MODEL_CORRECTION).angleCorrection();
            state.translationCorrection = blockEntity.getBlockState().getValue(OreCompressorBlock.FREEWHEEL_MODEL_CORRECTION).translation();
        }
    }

    @Override
    public void submit(OreCompressorBlockRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.scale(1.0f, -1.0f, 1.0f);
        poseStack.mulPose(Axis.YP.rotationDegrees(state.angleCorrection));
        poseStack.translate(state.translationCorrection.x(), state.translationCorrection.y(), state.translationCorrection.z());

        submitNodeCollector.submitModel(freewheelModel, state, poseStack, freewheelModel.renderType(TEXTURE), state.lightCoords, OverlayTexture.NO_OVERLAY, 0xFFFFFFFF, null, 0x00000000, null);

        poseStack.popPose();
    }
}
