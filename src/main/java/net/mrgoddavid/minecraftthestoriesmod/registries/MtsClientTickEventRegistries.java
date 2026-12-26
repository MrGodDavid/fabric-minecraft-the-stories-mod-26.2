package net.mrgoddavid.minecraftthestoriesmod.registries;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.mrgoddavid.minecraftthestoriesmod.client.particle.MtsParticleSpawner;
import net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail.ProjectileTrailManager;
import net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail.ProjectileTrailRenderer;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.TargetDummyDamageManager;
import net.mrgoddavid.minecraftthestoriesmod.networking.manager.ThirstClientManager;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 10/9/2026
 */
public final class MtsClientTickEventRegistries {

    public static void register() {
        MtsLogger.info("Custom End Client Tick Events");

        ClientTickEvents.END_CLIENT_TICK.register((client) -> {
            TargetDummyDamageManager.tick();

            if (client.player == null) {
                ThirstClientManager.reset();
                return;
            }
            if (client.level == null) {
                ProjectileTrailManager.clear();
                return;
            }

            ThirstClientManager.tick(client.player);
            client.level.entitiesForRendering().forEach(entity -> {
                if (entity instanceof Projectile projectile) {
                    ProjectileTrailManager.track(projectile);
                }
            });
            ProjectileTrailManager.update();
        });

        LevelRenderEvents.COLLECT_SUBMITS.register(context -> {
            context.submitNodeCollector().submitCustomGeometry(context.poseStack(), RenderTypes.dragonRays(), ProjectileTrailRenderer::render);
        });

        ClientEntityEvents.ENTITY_UNLOAD.register((entity, world) -> {
            Entity.RemovalReason reason = entity.getRemovalReason();
            if (reason == Entity.RemovalReason.DISCARDED || reason == Entity.RemovalReason.KILLED) {
                MtsParticleSpawner.removeEntity(entity.getUUID());
            }
        });
    }

    private MtsClientTickEventRegistries() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
