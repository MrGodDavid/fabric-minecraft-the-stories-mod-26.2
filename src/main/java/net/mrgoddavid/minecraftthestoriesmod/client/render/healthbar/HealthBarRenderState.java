package net.mrgoddavid.minecraftthestoriesmod.client.render.healthbar;

/**
 * @author Mr. GodDavid
 * @since 12/26/2026
 */
public interface HealthBarRenderState {

    float mts$getMaxHealth();

    float mts$getCurrentHealth();

    void mts$setMaxHealth(float maxHealth);

    void mts$setCurrentHealth(float health);
}
