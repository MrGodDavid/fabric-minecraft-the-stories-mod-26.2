package net.mrgoddavid.minecraftthestoriesmod.event.content;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.AbstractWoodlinEntity;

/**
 * @author Mr. GodDavid
 * @since 12/5/2026
 */
public interface WoodlinEntityInteractionEvents {

    Event<PlayerProximityEvent> PLAYER_ENTER = EventFactory.createArrayBacked(PlayerProximityEvent.class,
            (listeners) -> (player, woodlin) -> {
                for (PlayerProximityEvent event : listeners) {
                    event.onPlayerProximity(player, woodlin);
                }
            });

    Event<LivingEntityProximityEvent> NONPLAYER_LIVING_ENTITY_ENTER = EventFactory.createArrayBacked(LivingEntityProximityEvent.class,
            (listeners) -> (livingEntity, woodlin) -> {
                for (LivingEntityProximityEvent event : listeners) {
                    event.onNonPlayerLivingEntityProximity(livingEntity, woodlin);
                }
            });

    /**
     * @author Mr. GodDavid
     * @since 12/5/2026
     */
    @FunctionalInterface
    interface PlayerProximityEvent {

        void onPlayerProximity(ServerPlayer player, AbstractWoodlinEntity woodlin);
    }

    /**
     * @author Mr. GodDavid
     * @since 12/5/2026
     */
    @FunctionalInterface
    interface LivingEntityProximityEvent {

        void onNonPlayerLivingEntityProximity(LivingEntity nonPlayerLivingEntity, AbstractWoodlinEntity woodlin);
    }
}
