package net.mrgoddavid.minecraftthestoriesmod.entity.client.render.layer;

import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.model.OakieEntityModel;
import net.mrgoddavid.minecraftthestoriesmod.entity.client.render.OakieEntityRenderState;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.AbstractWoodlinEyesLayer;
import net.mrgoddavid.minecraftthestoriesmod.registries.MtsRenderTypes;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 10/18/2026
 */
public class OakieEyesLayer extends AbstractWoodlinEyesLayer<OakieEntityRenderState, OakieEntityModel> {

    public OakieEyesLayer(RenderLayerParent<OakieEntityRenderState, OakieEntityModel> renderer) {
        super(renderer);
    }

    @Override
    public @NonNull RenderType renderType() {
        return MtsRenderTypes.OAKIE_EYES;
    }
}
