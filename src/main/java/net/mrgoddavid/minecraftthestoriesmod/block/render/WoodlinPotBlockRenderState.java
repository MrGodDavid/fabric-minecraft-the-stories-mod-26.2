package net.mrgoddavid.minecraftthestoriesmod.block.render;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.mrgoddavid.minecraftthestoriesmod.block.model.WoodlinPotBranchType;

import java.util.Arrays;

public class WoodlinPotBlockRenderState extends BlockEntityRenderState {

    private final WoodlinPotBranchType[] branches = new WoodlinPotBranchType[]{
            WoodlinPotBranchType.NONE,
            WoodlinPotBranchType.NONE,
            WoodlinPotBranchType.NONE
    };

    public void setBranch(int slot, WoodlinPotBranchType type) {
        if (slot >= 0 && slot < branches.length) {
            branches[slot] = type;
        }
    }

    public WoodlinPotBranchType getBranch(int slot) {
        return slot >= 0 && slot < branches.length ? branches[slot] : WoodlinPotBranchType.NONE;
    }

    public WoodlinPotBranchType[] getBranches() {
        return Arrays.copyOf(branches, branches.length);
    }
}
