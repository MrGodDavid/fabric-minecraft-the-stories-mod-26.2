package net.mrgoddavid.minecraftthestoriesmod.registries;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.EnderExalterBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.EnricherBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.OreCompressorBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.SqueezerBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.SuperCrafterBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.block.entity.WoodlinPotBlockEntity;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.lang.ref.Reference;

import static net.mrgoddavid.minecraftthestoriesmod.block.MtsBlocks.*;

/**
 * Holds all block entities.
 *
 * @author Mr. GodDavid
 * @since 8/17/2026
 */
public class MtsBlockEntities {

    public static final BlockEntityType<SuperCrafterBlockEntity> SUPER_CRAFTER_BE = register("super_crafter_be", SuperCrafterBlockEntity::new, SUPER_CRAFTER_BLOCK);
    public static final BlockEntityType<EnricherBlockEntity> ENRICHER_BE = register("enricher_be", EnricherBlockEntity::new, ENRICHER);
    public static final BlockEntityType<EnderExalterBlockEntity> ENDER_EXALTER_BE = register("ender_exalter_be", EnderExalterBlockEntity::new, ENDER_EXALTER);
    public static final BlockEntityType<OreCompressorBlockEntity> ORE_COMPRESSOR_BE = register("ore_compressor_be", OreCompressorBlockEntity::new, ORE_COMPRESSOR);
    public static final BlockEntityType<SqueezerBlockEntity> SQUEEZER_BE = register("squeezer_be", SqueezerBlockEntity::new, SQUEEZER);
    public static final BlockEntityType<WoodlinPotBlockEntity> WOODLIN_POT_BE = register("woodlin_block_be", WoodlinPotBlockEntity::new, WOODLIN_POT);

    public static void register() {
        MtsLogger.info("Block Entities");

        BlockEntityTypes.SIGN.addValidBlock(ANCIENT_OAK_SIGN);
        BlockEntityTypes.SIGN.addValidBlock(ANCIENT_OAK_WALL_SIGN);

        BlockEntityTypes.SHELF.addValidBlock(ANCIENT_OAK_SHELF);
    }

    public static <T extends BlockEntity> BlockEntityType<T> register(String path, FabricBlockEntityTypeBuilder.Factory<T> factory, Block block) {
        return registerMultipleBlocks(path, factory, block);
    }

    public static <T extends BlockEntity> BlockEntityType<T> registerMultipleBlocks(String path, FabricBlockEntityTypeBuilder.Factory<T> factory, Block... validBlocks) {
        Identifier id = Constants.modId(path);
        if (validBlocks.length == 0) {
            MtsLogger.warn("Block entity type {} requires at least one valid block to be defined!", id);
        }
        if (id.getNamespace().equals("minecraft")) {
            Util.fetchChoiceType(References.BLOCK_ENTITY, id.getPath());
        }
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id,
                FabricBlockEntityTypeBuilder.create(factory, validBlocks).build());
    }

    private MtsBlockEntities() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

}
