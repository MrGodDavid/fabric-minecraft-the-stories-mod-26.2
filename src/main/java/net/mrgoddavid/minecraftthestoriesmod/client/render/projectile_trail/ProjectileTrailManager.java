package net.mrgoddavid.minecraftthestoriesmod.client.render.projectile_trail;

import com.google.common.collect.Maps;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/**
 * @author Mr. GodDavid
 * @since 12/25/2026
 */
public class ProjectileTrailManager {

    private static final Map<UUID, ProjectileTrail> TRAILS = Maps.newHashMap();
    private static final Map<UUID, Integer> PROJECTILE_COLORS = Maps.newHashMap();

    public static void track(Projectile projectile) {
        if (projectile.getOwner() instanceof Player player) {
            UUID uuid = projectile.getUUID();
            int color = PROJECTILE_COLORS.computeIfAbsent(uuid, _ -> ProjectileTrailWeaponRegistry.getHeldWeaponTrailColor(player));
            if (color == -1) {
                PROJECTILE_COLORS.remove(uuid);
                return;
            }

            long currentTick = projectile.level().getGameTime();
            TRAILS.computeIfAbsent(uuid, _ -> new ProjectileTrail(color)).add(projectile.position(), currentTick);
        }

    }

    public static void update() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            ProjectileTrailManager.clear();
            return;
        }

        long currentTick = mc.level.getGameTime();
        Iterator<Map.Entry<UUID, ProjectileTrail>> iterator = TRAILS.entrySet().iterator();
        while (iterator.hasNext()) {
            ProjectileTrail trail = iterator.next().getValue();
            trail.removeExpired(currentTick);
            if (trail.isExpired()) {
                iterator.remove();
            }
        }
    }

    public static void clear() {
        TRAILS.clear();
        PROJECTILE_COLORS.clear();
    }

    public static Map<UUID, ProjectileTrail> getTrails() {
        return Map.copyOf(TRAILS);
    }

    private ProjectileTrailManager() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
