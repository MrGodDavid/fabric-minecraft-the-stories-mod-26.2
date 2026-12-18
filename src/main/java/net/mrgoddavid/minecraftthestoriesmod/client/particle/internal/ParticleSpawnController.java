package net.mrgoddavid.minecraftthestoriesmod.client.particle.internal;

import com.google.common.collect.Maps;
import net.mrgoddavid.minecraftthestoriesmod.utils.app.dave.RandomPulse;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Timer;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * @author Mr. GodDavid
 * @since 12/15/2026
 */
public class ParticleSpawnController {

    private final Map<EffectKey, Timer> timers = Maps.newHashMap();

    public boolean spawnParticle(
            final UUID entityUUID,
            final String effectId,
            final Timer initialTimer,
            final RandomPulse pulse,
            final boolean disableRandomPulse,
            final Runnable spawningOperation
    ) {
        Objects.requireNonNull(entityUUID, "entityUUID cannot be null");
        Objects.requireNonNull(effectId, "effectId cannot be null");
        Objects.requireNonNull(initialTimer, "initialTimer cannot be null");
        Objects.requireNonNull(pulse, "pulse cannot be null");
        Objects.requireNonNull(spawningOperation, "spawningOperation cannot be null");

        if (!disableRandomPulse && pulse.isLock()) return false;
        EffectKey key = new EffectKey(entityUUID, effectId);
        Timer timer = this.timers.computeIfAbsent(key, ignored -> initialTimer);
        if (!timer.pass(Timer.Criterion.ALWAYS_TRUE)) return false;
        try {
            spawningOperation.run();
        } finally {
            timer.reset();
        }
        return true;
    }

    public void removeEntity(UUID entityUUID) {
        Objects.requireNonNull(entityUUID, "entityUUID cannot be null");
        timers.keySet().removeIf(key -> key.entityUUID().equals(entityUUID));
    }

    public void removeEffect(UUID entityUUID, String effectId) {
        Objects.requireNonNull(entityUUID, "entityUUID cannot be null");
        Objects.requireNonNull(effectId, "effectId cannot be null");
        this.timers.remove(new EffectKey(entityUUID, effectId));
    }

    public void clear() {
        this.timers.clear();
    }

    public int size() {
        return this.timers.size();
    }

    /**
     * @author Mr. GodDavid
     * @since 12/15/2026
     */
    private record EffectKey(UUID entityUUID, String effectId) {
    }
}
