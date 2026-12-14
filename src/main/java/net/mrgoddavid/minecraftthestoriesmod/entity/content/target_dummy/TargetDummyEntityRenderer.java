package net.mrgoddavid.minecraftthestoriesmod.entity.content.target_dummy;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleTypes;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.ParticleSpawnRules;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.TargetDummyDamageManager;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityModelLayers;
import net.mrgoddavid.minecraftthestoriesmod.registries.entity.MtsEntityTextures;
import net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.RandomPulse;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Timer;
import org.joml.Quaternionf;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 9/25/2026
 */
public class TargetDummyEntityRenderer extends LivingEntityRenderer<TargetDummyEntity, TargetDummyRenderState, TargetDummyModel> {

    private static final RandomPulse pulse = RandomPulse.builder(100).origin(0).bound(100).probability(50).build();

    public TargetDummyEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new TargetDummyModel(context.bakeLayer(MtsEntityModelLayers.TARGET_DUMMY)), 0.6F);
    }

    @Override
    public @NonNull Identifier getTextureLocation(TargetDummyRenderState state) {
        return MtsEntityTextures.TARGET_DUMMY;
    }

    @Override
    public TargetDummyRenderState createRenderState() {
        return new TargetDummyRenderState();
    }

    @Override
    public void extractRenderState(TargetDummyEntity entity, TargetDummyRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.entityUUID = entity.getUUID();
    }

    @Override
    public void submit(TargetDummyRenderState state, @NonNull PoseStack poseStack, @NonNull SubmitNodeCollector submitNodeCollector, @NonNull CameraRenderState camera) {
        super.submit(state, poseStack, submitNodeCollector, camera);
        Minecraft mc = Minecraft.getInstance();

        // Spawn particles around entity
//        pulse.tick();
//        MtsParticleSpawner.spawnCircle(mc, pulse, MtsParticleTypes.ENRICHER_WASTE_PARTICLE, state.entityUUID, "spawn_circle_1", new Timer(60), state, 2, 4, ParticleSpawnMode.CIRCLE_SIXTEEN_DIR, true);
//        MtsParticleSpawner.spawnSquare(mc, pulse, MtsParticleTypes.RED_CLOUD_PARTICLE,state.entityUUID, "spawn_square_1",  new Timer(60), state, 3, 5, 1, ParticleSpawnMode.SQUARE_FILL_IN, false);
//        MtsParticleSpawner.spawnTriangle(mc, pulse, MtsParticleTypes.RED_CLOUD_PARTICLE, state.entityUUID, "spawn_triangle_1", new Timer(60), state, 5, 5, 2, ParticleSpawnMode.EQUILIBRIUM_TRIANGLE_CONTINUOUS, false);
//        MtsParticleSpawner.spawnTriangle(mc, pulse, MtsParticleTypes.OAKIE_REGENERATION_PARTICLE, state.entityUUID, "spawn_triangle_2", new Timer(40), state, 7, Constants.Universal.DOUBLE_PLACEHOLDER, Constants.Universal.INTEGER_PLACEHOLDER,
//                () -> MtsParticleSpawner.vertexRuleBuilder()
//                        .add(2, 3)
//                        .add(3, 4)
//                        .add(1, 0).build(),
//                ParticleSpawnMode.TRIANGLE_VERTEX, false);
//
        //region debug purposes
        if (false) {
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.ACACIANIA_SWIFTNESS_PARTICLE, state.entityUUID, "spawn_point_particle_1", new Timer(40), state, 1, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.BIRCHIA_JUMPING_BOOST_PARTICLE, state.entityUUID, "spawn_point_particle_2", new Timer(40), state, 2, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.CHERRINIA_ENTICEMENT_PARTICLE, state.entityUUID, "spawn_point_particle_3", new Timer(40), state, 3, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.DENSE_OAKIE_STRENGTH_PARTICLE, state.entityUUID, "spawn_point_particle_4", new Timer(40), state, 4, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.JUNMI_HYDRATION_PARTICLE, state.entityUUID, "spawn_point_particle_5", new Timer(40), state, 5, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.MANGROLINO_SWIMMER_BOOST_PARTICLE, state.entityUUID, "spawn_point_particle_6", new Timer(40), state, 6, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.OAKIE_REGENERATION_PARTICLE, state.entityUUID, "spawn_point_particle_7", new Timer(40), state, 7, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.LIGHT_OAKIE_INVISIBILITY_PARTICLE, state.entityUUID, "spawn_point_particle_8", new Timer(40), state, 8, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.SPRUCIA_ATTACK_SPEED_PARTICLE, state.entityUUID, "spawn_point_particle_9", new Timer(40), state, 9, 10, 0, false, false);

            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.RED_CLOUD_PARTICLE, state.entityUUID, "red_cloud_particle", new Timer(40), state, 10, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.ORANGE_CLOUD_PARTICLE, state.entityUUID, "orange_cloud_particle", new Timer(40), state, 11, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.YELLOW_CLOUD_PARTICLE, state.entityUUID, "yellow_cloud_particle", new Timer(40), state, 12, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.GREEN_CLOUD_PARTICLE, state.entityUUID, "green_cloud_particle", new Timer(40), state, 13, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.BLUE_CLOUD_PARTICLE, state.entityUUID, "blue_cloud_particle", new Timer(40), state, 14, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.INDIGO_CLOUD_PARTICLE, state.entityUUID, "indigo_cloud_particle", new Timer(40), state, 15, 10, 0, false, false);
            MtsParticleSpawner.point(mc, pulse, MtsParticleTypes.VIOLET_CLOUD_PARTICLE, state.entityUUID, "violet_cloud_particle", new Timer(40), state, 16, 10, 0, false, false);
        }

        if (false) {
            MtsParticleSpawner.equilibriumTriangle(
                    mc,
                    pulse,
                    MtsParticleTypes.RED_CLOUD_PARTICLE,
                    state.entityUUID,
                    "equilibrium_triangle_border_testing",
                    new Timer(40),
                    state,
                    0.0D,
                    10,
                    4,
                    ParticleSpawnRules.EQUILIBRIUM_SPAWN_RULES.EQUILIBRIUM_TRIANGLE_CONTINUOUS,
                    false,
                    true
            );
            MtsParticleSpawner.fillEquilibriumTriangle(
                    mc,
                    pulse,
                    MtsParticleTypes.BIRCHIA_JUMPING_BOOST_PARTICLE,
                    state.entityUUID,
                    "equilibrium_triangle_testing",
                    new Timer(120),
                    state,
                    0.0D,
                    10,
                    2,
                    ParticleSpawnRules.EQUILIBRIUM_TRIANGLE_FILL_RULES.FILL_EQUILIBRIUM_TRIANGLE_CONTINUOUS,
                    false,
                    false
            );
        }

        if (false) {
            MtsParticleSpawner.regularPentagon(
                    mc,
                    pulse,
                    MtsParticleTypes.ORANGE_CLOUD_PARTICLE,
                    state.entityUUID,
                    "regular_pentagon_pattern",
                    new Timer(40),
                    state,
                    0.0D,
                    10,
                    2,
                    ParticleSpawnRules.PENTAGON_SPAWN_RULES.REGULAR_PENTAGON_VERTEX_CONTINUOUS,
                    false,
                    true
            );
            MtsParticleSpawner.regularHexagon(
                    mc,
                    pulse,
                    MtsParticleTypes.GREEN_CLOUD_PARTICLE,
                    state.entityUUID,
                    "regular_pentagon_pattern",
                    new Timer(40),
                    state,
                    0.0D,
                    20,
                    2,
                    ParticleSpawnRules.HEXAGON_SPAWN_RULES.REGULAR_HEXAGON_VERTEX_CONTINUOUS,
                    false,
                    true
            );
            MtsParticleSpawner.regularOctagon(
                    mc,
                    pulse,
                    MtsParticleTypes.VIOLET_CLOUD_PARTICLE,
                    state.entityUUID,
                    "regular_pentagon_pattern",
                    new Timer(40),
                    state,
                    0.0D,
                    30,
                    2,
                    ParticleSpawnRules.OCTAGON_SPAWN_RULES.REGULAR_OCTAGON_VERTEX_CONTINUOUS,
                    false,
                    true
            );
        }

        //endregion

//        MtsParticleSpawner.fillCircle(mc, pulse, MtsParticleTypes.OAKIE_REGENERATION_PARTICLE, state.entityUUID, "spawn_filling_circle_1", new Timer(40), state, 0, 5, 2, ParticleSpawnMode.FILL_CIRCLE_SIXTEEN_DIR, false);

        // If the entity was hurt by the player.
        if (TargetDummyDamageManager.getDamageNumbers().isEmpty()) return;

        // Render the text into the world space from client side. (Pretty sure this is in the client side.)
        Font font = mc.font;
        for (TargetDummyDamageManager.TargetDummyDamageNumber damageNumber : TargetDummyDamageManager.getDamageNumbers()) {
            String text = formatText(damageNumber.getDamage());
            float width = font.width(text);
            int alpha = (int) (damageNumber.getAlpha() * 255.0F);
            int color = (alpha << 24) | 0xFFFFFF;

            poseStack.pushPose();
            poseStack.translate(damageNumber.getXOffset(), damageNumber.getY() - state.y, damageNumber.getZOffset());
            poseStack.mulPose(new Quaternionf(camera.orientation));
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            poseStack.scale(-0.025F, -0.025F, 0.025F);
            submitNodeCollector.submitText(poseStack, -width / 2.0F, -4.0F, Component.literal(text).getVisualOrderText(), false, Font.DisplayMode.SEE_THROUGH, 0xF000F0, color, 0, 0);
            poseStack.popPose();
        }
    }

    private String formatText(float damage) {
        if (damage == Math.round(damage)) {
            return Integer.toString(Math.round(damage));
        }
        return String.format("%.1f", damage);
    }
}
