package net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.image;

import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 10/14/2026
 */
public final class DaveImageCropperApp {

    private DaveImageCropperApp() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }

    private static final String[] FILE_NAMES = new String[] {
//            "acaciania_swiftness",
//            "birchia_jumping_boost",
//            "cherrinia_enticement",
//            "dense_oakie_strength",
//            "junmi_hydration",
//            "light_oakie_invisibility",
//            "mangrolino_swimmer_boost",
//            "sprucia_attack_speed"
//            "lemon_leaf"
//            "wither_bow_pulling",
            "emerald_forbidden_archer_bow_pulling"
    };

    public static void main(final String[] args) {

        for (String fileName : FILE_NAMES) {
            ImageCropperContext particleAtlasCropperContext = ImageCropperContext.builder()
                    .inputDirectory(Constants.Paths.PATH_TO_ATLASES)
                    .outputDirectory(Constants.Paths.PATH_TO_ITEM)
                    .fileName(fileName)
                    .width(16)
                    .height(16)
                    .build();
            AtlasCropper.crop(particleAtlasCropperContext);
        }
    }
}
