package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.mrgoddavid.minecraftthestoriesmod.event.content.WoodlinEntityInteractionEvents;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

/**
 * @author Mr. GodDavid
 * @since 12/5/2026
 */
public interface CircularAOEWoodlin<T extends AbstractWoodlinEntity> {

    Set<UUID> PLAYER_INSIDE_AOE = new HashSet<>();

    double getRadiusSq();

    ServerLevel getLevel();

    T self();

    default void updatePlayerProximity() {
        double radiusSq = this.getRadiusSq();
        Set<UUID> currentPlayers = new HashSet<>();
        for (ServerPlayer player : this.getLevel().players()) {
            if (player.distanceToSqr(this.self()) <= radiusSq) {
                currentPlayers.add(player.getUUID());
                if (PLAYER_INSIDE_AOE.add(player.getUUID())) {
                    WoodlinEntityInteractionEvents.PLAYER_ENTER.invoker().onPlayerProximity(player, this.self());
                }
            }
        }

        Iterator<UUID> iterator = currentPlayers.iterator();

    }
}
