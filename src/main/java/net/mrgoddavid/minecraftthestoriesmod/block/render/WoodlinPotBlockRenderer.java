package net.mrgoddavid.minecraftthestoriesmod.block.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import net.mrgoddavid.minecraftthestoriesmod.block.model.WoodlinPotBranchModel;
import net.mrgoddavid.minecraftthestoriesmod.block.model.WoodlinPotBranchType;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.WoodlinPotBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.utils.directory.Directory;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import org.jspecify.annotations.Nullable;

/**
 * @author Mr. GodDavid
 * @since 11/8/2026
 */
public class WoodlinPotBlockRenderer implements BlockEntityRenderer<WoodlinPotBlockEntity, WoodlinPotBlockRenderState> {

    private static final String directory = Directory.builder().textures().block().build().toString().concat("woodlin_pot_branch.png");
    public static final Identifier TEXTURE = Constants.modId(directory);
    private final WoodlinPotBranchModel branchModel;
    private final WoodlinPotBranchModel branchModel1;
    private final WoodlinPotBranchModel branchModel2;

    public WoodlinPotBlockRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(MtsEntityModelLayers.WOODLIN_POT);
        this.branchModel = new WoodlinPotBranchModel(root);
        this.branchModel1 = new WoodlinPotBranchModel(root);
        this.branchModel2 = new WoodlinPotBranchModel(root);
    }

    @Override
    public WoodlinPotBlockRenderState createRenderState() {
        return new WoodlinPotBlockRenderState();
    }

    @Override
    public void submit(WoodlinPotBlockRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        this.updateBranchVisibility(state);
        submitNodeCollector.submitModel(branchModel, state, poseStack, branchModel.renderType(TEXTURE), state.lightCoords, OverlayTexture.NO_OVERLAY, 0xFFFFFFFF, null, 0x00000000, null);
        poseStack.translate(1, 0, 0);
        submitNodeCollector.submitModel(branchModel1, state, poseStack, branchModel1.renderType(TEXTURE), state.lightCoords, OverlayTexture.NO_OVERLAY, 0xFFFFFFFF, null, 0x00000000, null);
        poseStack.translate(1, 0, 0);
        submitNodeCollector.submitModel(branchModel2, state, poseStack, branchModel2.renderType(TEXTURE), state.lightCoords, OverlayTexture.NO_OVERLAY, 0xFFFFFFFF, null, 0x00000000, null);
    }

    private void updateBranchVisibility(WoodlinPotBlockRenderState state) {
        this.branchModel.base().visible = state.getBranch(0) != WoodlinPotBranchType.NONE;
        this.branchModel1.base().visible = state.getBranch(1) != WoodlinPotBranchType.NONE;
        this.branchModel2.base().visible = state.getBranch(2) != WoodlinPotBranchType.NONE;
    }

    @Override
    public void extractRenderState(WoodlinPotBlockEntity blockEntity, WoodlinPotBlockRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        for (int slot = 0; slot < WoodlinPotBlockEntity.MAX_WOODLINS; slot++) {
            state.setBranch(slot, blockEntity.isFull() ? WoodlinPotBranchType.from(blockEntity.getOccupant(slot).entityType()) : WoodlinPotBranchType.NONE);
        }
    }
}
