package net.mrgoddavid.minecraftthestoriesmod.registries.entity;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.monster.Enemy;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.AbstractWoodlinEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.acaciania.AcacianiaEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.birchia.BirchiaEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.cherrinia.CherriniaEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.dense_oakie.DenseOakieEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.junmi.JunmiEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.light_oakie.LightOakieEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.mangrolino.MangrolinoEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.oakie.OakieEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.sprucia.SpruciaEntity;
import net.mrgoddavid.minecraftthestoriesmod.event.content.WoodlinEntityInteractionEvents;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.MtsLogger;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

/**
 * @author Mr. GodDavid
 * @since 12/5/2026
 */
@SuppressWarnings("SpellCheckingInspection")
public final class WoodlinEventRegistries {

    public static void register() {
        MtsLogger.info("Custom Woodlin Events");

        WoodlinEntityInteractionEvents.PLAYER_ENTER.register((player, woodlin) -> {
            MtsLogger.info("PLAYER ENTER EVENT: " + player.getName().getString());
            boolean grantExtraEffects = woodlin.isEnchanting() && woodlin.isOwnedBy(player);
            switch (woodlin) {
                // ACACIANIA
                case AcacianiaEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MtsMobEffects.ENERGETIC, 600, 1, false, true, true));

                    } else {
                        if (!player.hasEffect(MtsMobEffects.PLODDING_OF_ACACIANIA)) {
                            player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 600, 1, false, true, true));
                        }
                    }
                }
                // BIRCHIA
                case BirchiaEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 600, 1, false, true, true));

                    } else {
                        player.addEffect(new MobEffectInstance(MtsMobEffects.CRAWLING_OF_BIRCHIA, 600, 1, false, true, true));
                    }
                }
                // CHERRINIA
                case CherriniaEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 300, 2, false, true, true));
                    } else {
                        player.addEffect(new MobEffectInstance(MtsMobEffects.ENTICING_OF_CHERRINIA, 300, 2, false, true, true));
                    }
                }
                // DENSE OAKIE
                case DenseOakieEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 600, 1, false, true, true));
                    } else {
                        player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 600, 1, false, true, true));
                    }
                }
                // JUNMI
                case JunmiEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MtsMobEffects.HYDRATION, 600, 1, false, true, true));
                    } else {
                        player.addEffect(new MobEffectInstance(MtsMobEffects.THIRSTY, 600, 1, false, true, true));
                    }
                }
                // MANGROLINO
                case MangrolinoEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 600, 1, false, true, true));

                    }
                }
                // OAKIE
                case OakieEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1, false, true, true));
                        player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 600, 0, false, true, true));

                    } else {
                        if (!player.hasEffect(MtsMobEffects.LEECH_OF_OAKIE)) {
                            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 0, false, true, true));
                        }
                    }
                }
                // LIGHT OAKIE
                case LightOakieEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 600, 1, false, true, true));

                    } else {
                        player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 600, 1, false, true, true));
                    }
                }
                // SPRUCIA
                case SpruciaEntity _ -> {
                    if (grantExtraEffects) {
                        player.addEffect(new MobEffectInstance(MobEffects.SPEED, 600, 1, false, true, true));
                        player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 600, 1, false, true, true));

                    } else {
                        player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 600, 1, false, true, true));
                    }
                }
                default -> {
                    // Unsupported Woodlin type.
                }
            }
        });

        WoodlinEntityInteractionEvents.NONPLAYER_LIVING_ENTITY_ENTER.register((entity, woodlin) -> {
            boolean isEnchanting = woodlin.isEnchanting();
            switch (woodlin) {
                case AcacianiaEntity _ -> {
                    if (entity instanceof Enemy) {
                        entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, (isEnchanting ? 160 : 100), (isEnchanting ? 2 : 1)));

                    } else if (entity instanceof AbstractWoodlinEntity otherWoodlin) {
                        otherWoodlin.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 160, 1));
                    }
                }
                case BirchiaEntity _ -> {
                    if (entity instanceof Enemy) {
                        entity.addEffect(new MobEffectInstance(MtsMobEffects.CRAWLING_OF_BIRCHIA, 160, 1));

                    } else if (entity instanceof AbstractWoodlinEntity otherWoodlin) {
                        if (!(entity instanceof DenseOakieEntity || entity instanceof LightOakieEntity)) {
                            otherWoodlin.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 160, 1));
                        }
                    }
                }
                case CherriniaEntity _ -> {
                    if (isEnchanting) {
                        if (entity instanceof Enemy) {
                            entity.addEffect(new MobEffectInstance(MtsMobEffects.ENTICING_OF_CHERRINIA, 160, 2));
                        }
                    }
                }
                case DenseOakieEntity _ -> {
                    if (entity instanceof Enemy) {
                        entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 160, isEnchanting ? 2 : 1));
                    }
                }
                case JunmiEntity _ -> {

                }
                case MangrolinoEntity _ -> {
                    if (entity instanceof Enemy) {
                        entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, (isEnchanting ? 150 : 100), (isEnchanting ? 2 : 1)));
                        entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, (isEnchanting ? 150 : 100), (isEnchanting ? 2 : 1)));
                    }
                }
                case OakieEntity _ -> {
                    if (entity instanceof OakieEntity oakie) {
                        oakie.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 100, 2));

                    } else if (entity instanceof Enemy) {
                        entity.addEffect(new MobEffectInstance(MtsMobEffects.LEECH_OF_OAKIE, (isEnchanting ? 150 : 100), (isEnchanting ? 2 : 1)));
                    }
                }
                case LightOakieEntity _ -> {
                    if (entity instanceof Enemy) {
                        entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, (isEnchanting ? 150 : 100), (isEnchanting ? 2 : 1)));
                    }
                }
                case SpruciaEntity _ -> {
                }
                default -> {
                    MtsLogger.error("Interesting... How could you be here? [" + woodlin.getClass().getSimpleName() + "]");
                    ErrorMessageBuilder.infoAndThrow(WoodlinEventRegistries.class, ThrowReason.SWITCH_CASE_OUT_OF_SCOPE);
                }
            }
        });
    }

    private WoodlinEventRegistries() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
