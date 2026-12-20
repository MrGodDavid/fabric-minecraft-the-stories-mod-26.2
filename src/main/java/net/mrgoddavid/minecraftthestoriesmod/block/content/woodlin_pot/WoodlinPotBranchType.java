package net.mrgoddavid.minecraftthestoriesmod.block.content.woodlin_pot;

import net.minecraft.world.entity.EntityType;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTypes;

/**
 * @author Mr. GodDavid
 * @since 12/19/2026
 */
public enum WoodlinPotBranchType {

    NONE,
    OAKIE;

    public static WoodlinPotBranchType from(EntityType<?> entityType) {
        if (entityType == MtsEntityTypes.OAKIE) return OAKIE;
        return NONE;
    }
}
