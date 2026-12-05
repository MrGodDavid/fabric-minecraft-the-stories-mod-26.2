package net.mrgoddavid.minecraftthestoriesmod.client.model.effects;

import com.google.common.collect.Maps;
import net.minecraft.world.entity.player.Player;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.util.Map;
import java.util.UUID;

/**
 * @author Mr. GodDavid
 * @since 11/29/2026
 */
public class MtsAnimationHandler {

    private final int durationTicks;
    private final Map<UUID, MtsAnimationTimer> animations = Maps.newHashMap();

    public MtsAnimationHandler(int durationTicks) {
        if (durationTicks <= 0) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.BAD_TIMER_PASS_METHOD_ARGUMENT_CONDITION, durationTicks);
        }
        this.durationTicks = durationTicks;
    }

    public void start(Player player) {
        UUID uuid = player.getUUID();
        MtsAnimationTimer timer = new MtsAnimationTimer(this.durationTicks);
        timer.start(player.level().getGameTime());
        this.animations.put(uuid, timer);
    }

    /**
     * Use this when I don't want repeated hits to reset the animation
     *
     * @param player player who is playing this animation.
     * @return true if the animation is not playing.
     */
    public boolean startIfNotPlaying(Player player) {
        if (this.isPlaying(player)) return false;
        this.start(player);
        return true;
    }

    public float getProgress(Player player, float partialTicks) {
        MtsAnimationTimer timer = animations.get(player.getUUID());
        if (timer == null) return 0.0F;
        long gameTime = player.level().getGameTime();
        float progress = timer.getProgress(gameTime, partialTicks);
        if (timer.isFinished(gameTime)) {
            animations.remove(player.getUUID());
        }
        return progress;
    }


    public boolean isPlaying(Player player) {
        MtsAnimationTimer timer = animations.get(player.getUUID());
        return timer != null && timer.isPlaying(player.level().getGameTime());
    }

    public void stop(Player player) {
        this.animations.remove(player.getUUID());
    }

    public boolean hasAnimation(Player player) {
        return this.animations.containsKey(player.getUUID());
    }
}
