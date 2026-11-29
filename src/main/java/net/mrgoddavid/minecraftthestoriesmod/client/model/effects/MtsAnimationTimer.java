package net.mrgoddavid.minecraftthestoriesmod.client.model.effects;

import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 11/29/2026
 */
public class MtsAnimationTimer {

    private final int durationTicks;
    private long startTick;
    private boolean started;

    public MtsAnimationTimer(int durationTicks) {
        if (durationTicks <= 0) {
            ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.BAD_TIMER_PASS_METHOD_ARGUMENT_CONDITION, durationTicks);
        }
        this.durationTicks = durationTicks;
    }

    public void start(long startTick) {
        this.startTick = startTick;
        this.started = true;
    }

    public void reset() {
        this.started = false;
        this.startTick = 0L;
    }

    public float getElapsedTicks(long currentTick, float partialTick) {
        if (!this.started) return 0;
        return Math.max(0.0F, (currentTick - this.startTick) + partialTick);
    }

    public float getProgress(long currentTick, float partialTick) {
        float elapsed = this.getElapsedTicks(currentTick, partialTick);
        return Math.clamp(elapsed / this.durationTicks, 0.0F, 1.0F);
    }

    public boolean isPlaying(long currentTick) {
        return this.started && (currentTick - this.startTick) < this.durationTicks;
    }

    public boolean isFinished(long currentTick) {
        return this.started && (currentTick - this.startTick) >= this.durationTicks;
    }
}
