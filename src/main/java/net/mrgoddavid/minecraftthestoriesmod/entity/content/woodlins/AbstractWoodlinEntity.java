package net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.mangrolino.MangrolinoEntity;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.client.EntityUtils;
import net.mrgoddavid.minecraftthestoriesmod.world.mob_effect.MtsMobEffects;
import net.mrgoddavid.minecraftthestoriesmod.entity.ai.goal.AvoidBiomeGoal;
import net.mrgoddavid.minecraftthestoriesmod.entity.content.woodlins.oakie.OakieEntity;
import net.mrgoddavid.minecraftthestoriesmod.event.content.WoodlinEntityInteractionEvents;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItems;
import net.mrgoddavid.minecraftthestoriesmod.utils.list.ListsOperator;
import net.mrgoddavid.minecraftthestoriesmod.utils.list.MtsElementSets;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Timer;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.*;

/**
 * @author Mr. GodDavid
 * @since 11/2/2026
 */
@SuppressWarnings({"NullableProblems", "SpellCheckingInspection", "resource"})
public abstract class AbstractWoodlinEntity extends TamableAnimal {

    protected static final EntityDataAccessor<Boolean> DATA_USING_ABILITY = SynchedEntityData.defineId(AbstractWoodlinEntity.class, EntityDataSerializers.BOOLEAN); // communicate between server and client.
    protected static final EntityDataAccessor<Boolean> DATA_DEFENDING = SynchedEntityData.defineId(AbstractWoodlinEntity.class, EntityDataSerializers.BOOLEAN);
    protected static final List<ResourceKey<Biome>> BASE_WOODLIN_FORBIDDEN_BIOMES = ListsOperator.addition(Constants.BIOMES.DESERT_BIOMES, Constants.BIOMES.BADLAND_BIOMES);
    protected final byte STAND_EVENT = 99;
    private final MtsElementSets.Trio<Item, Item, Item> woodlinInteractableItems;
    private final WoodlinContext woodlinContext;
    protected final Set<UUID> cursedEntities = new HashSet<>();
    protected final Set<UUID> livingEntitiesInsideAOE = new HashSet<>();
    // reusable collections for AOE updates.
    private final Set<UUID> currentEntitiesInsideAOE = new HashSet<>();
    private final List<LivingEntity> entitiesInEnchantingRegion = new ArrayList<>();

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState enchantingAnimationState = new AnimationState();
    public final AnimationState disenchantingAnimationState = new AnimationState();
    public final AnimationState tameAnimationState = new AnimationState();

    protected AbstractWoodlinEntity(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
        this.woodlinContext = this.registerWoodlinContexts();
        this.woodlinInteractableItems = this.registerWoodlinInteractableItems();
    }

    /**
     * First one is item for taming woodlines; the second is used for healing; the third one is used for
     * enchanting/disenchanting.
     */
    protected abstract MtsElementSets.Trio<Item, Item, Item> registerWoodlinInteractableItems();

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(DATA_USING_ABILITY, false);
        entityData.define(DATA_DEFENDING, false);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.store("enemies_are_cursed", Codec.list(Codec.STRING), this.cursedEntities.stream().map(UUID::toString).toList());
        output.store("players_inside_aoe", Codec.list(Codec.STRING), this.livingEntitiesInsideAOE.stream().map(UUID::toString).toList());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.cursedEntities.clear();
        List<String> savedUUIDs = input.read("enemies_are_cursed", Codec.list(Codec.STRING)).orElse(List.of());
        for (String uuid : savedUUIDs) {
            try {
                this.cursedEntities.add(UUID.fromString(uuid));
            } catch (IllegalArgumentException _) {
            }
        }
        List<String> playersInsideAOE = input.read("players_inside_aoe", Codec.list(Codec.STRING)).orElse(List.of());
        for (String uuid : playersInsideAOE) {
            try {
                this.livingEntitiesInsideAOE.add(UUID.fromString(uuid));
            } catch (IllegalArgumentException _) {
            }
        }
        this.setAlerting(!this.cursedEntities.isEmpty());
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        WoodlinContext woodlinContext = this.registerWoodlinContexts();
        if (!(this instanceof MangrolinoEntity)) {
            this.goalSelector.addGoal(0, new FloatGoal(this));
        }
        this.goalSelector.addGoal(1, new TamableAnimalPanicGoal(
                woodlinContext.getDoubleOrThrow(WoodlinContext.TAMED_ANIMAL_PANIC_SPEED_MODIFIER), DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES)
        );
        this.goalSelector.addGoal(2, new AvoidBiomeGoal(this, BASE_WOODLIN_FORBIDDEN_BIOMES,
                woodlinContext.getFloatOrThrow(WoodlinContext.WOODLIN_FLEEING_FORBIDDEN_BIOME_SAFE_DISTANCE),
                woodlinContext.getDoubleOrThrow(WoodlinContext.WOODLIN_FLEEING_FORBIDDEN_BIOME_WALK_SPEED_MODIFIER),
                woodlinContext.getDoubleOrThrow(WoodlinContext.WOODLIN_FLEEING_FORBIDDEN_BIOME_SPRINT_SPEED_MODIFIER)
        ));
        this.goalSelector.addGoal(3, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(4, new AbstractWoodlinEntity.WoodlinFollowOwnerGoal(this,
                woodlinContext.getDoubleOrThrow(WoodlinContext.TAMED_ANIMAL_FOLLOW_OWNER_SPEED_MODIFIER),
                woodlinContext.getFloatOrThrow(WoodlinContext.TAMED_ANIMAL_FOLLOW_OWNER_START_DISTANCE),
                woodlinContext.getFloatOrThrow(WoodlinContext.TAMED_ANIMAL_FOLLOW_OWNER_STOP_DISTANCE)
        ));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class,
                woodlinContext.getFloatOrThrow(WoodlinContext.ENTITY_RANDOMLY_LOOK_DISTANCE)
        ));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.registerBehavioralGoals();
    }

    /**
     * Be aware of registering the goals.
     * <pre>{@code
     * GOAL_NAME                        PRIORITY
     * FloatGoal                            0
     * TamableAnimalPanicGoal               1
     * SitWhenOrderedToGoal                 3
     * FollowOwnerGoal                      4
     * LookAtPlayerGoal                     7
     * RandomLookAroundGoal                 7
     * }
     * </pre>
     */
    protected abstract void registerBehavioralGoals();

    protected abstract WoodlinContext registerWoodlinContexts();

    @Override
    public boolean isFood(ItemStack itemStack) {
        return false;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return null;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        boolean isTameItemCorrect = itemStack.is(Optional.ofNullable(this.woodlinInteractableItems.first()).orElse(MtsItems.PUBLIC_ENEMY_EFFECT_ICON));

        if (!this.level().isClientSide()) {
            if (!isBaby()) {
                // taming
                if (!isTame() && isTameItemCorrect) {
                    itemStack.consume(1, player);
                    this.tryToTame(player);
                    return InteractionResult.SUCCESS;
                }

                // performing actions once it is tamed by player.
                if (isTame() && isOwnedBy(player)) {
                    // healing
                    if (itemStack.is(Optional.ofNullable(this.woodlinInteractableItems.second()).orElse(MtsItems.PUBLIC_ENEMY_EFFECT_ICON))
                            && this.getHealth() < this.getMaxHealth()) {
                        this.feed(player, hand, itemStack, 2.0F, 2.0F);
                        this.spawnHealingParticles();
                        return InteractionResult.SUCCESS;
                    }

                    // enchant & disenchant
                    if (itemStack.is(Optional.ofNullable(this.woodlinInteractableItems.third()).orElse(MtsItems.PUBLIC_ENEMY_EFFECT_ICON))) {
                        boolean shouldEnchant = !this.isEnchanting();
                        this.setOrderedToSit(shouldEnchant);
                        this.setGlowingTag(shouldEnchant);
                        return InteractionResult.SUCCESS;
                    }

                    InteractionResult result = super.mobInteract(player, hand);
                    if (result.consumesAction()) {
                        return result;
                    }
                }
            }
        }

        return (this.isOwnedBy(player) || this.isTame() || isTameItemCorrect)
                ? InteractionResult.CONSUME
                : InteractionResult.PASS;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
        if (source.is(DamageTypes.SWEET_BERRY_BUSH)) {
            return false;
        }
        return super.hurtServer(level, source, damage);
    }

    @Override
    public void setOrderedToSit(boolean orderedToSit) {
        super.setOrderedToSit(orderedToSit);
        this.setInSittingPose(orderedToSit);

        this.jumping = false;
        this.navigation.stop();
        this.setTarget(null);

        if (!orderedToSit && !this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, STAND_EVENT);
        }
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        super.onSyncedDataUpdated(accessor);
        if (DATA_FLAGS_ID.equals(accessor)) {
            if (this.level().isClientSide()) {
                this.updateEnchantingAnimation();
            }
        }
        this.handleAbilityUsageAnimation(accessor);
    }

    protected abstract void handleAbilityUsageAnimation(EntityDataAccessor<?> accessor);

    @Override
    public void handleEntityEvent(byte id) {
        super.handleEntityEvent(id);
        if (id == EntityEvent.TAMING_SUCCEEDED) {
            this.tameAnimationState.start(this.tickCount);
            this.updateEnchantingAnimation();
        }
        if (id == STAND_EVENT) {
            this.disenchantingAnimationState.start(this.tickCount);
        }
    }

    @Override
    public void tick() {
        super.tick();
        // Client side.
        if (this.level().isClientSide()) {
            this.updateIdleAnimation();
            this.updateTameAnimation();
            this.updateEnchantingAnimation();
            this.updateDisenchantingAnimation();

            this.additionalEntityClientSideTick();
        }
        // Server side.
        else {
            ServerLevel level = (ServerLevel) this.level();
            this.updateEnchantingRegionEntities(level);
            this.checkIfAlerting(level);

            this.addAdditionalEntityServerSideTick(level);
        }
    }

    private void updateEnchantingRegionEntities(ServerLevel level) {
        Set<UUID> currentEntities = this.currentEntitiesInsideAOE;
        List<LivingEntity> entities = this.entitiesInEnchantingRegion;
        currentEntities.clear();
        entities.clear();

        level.getEntities(EntityTypeTest.forClass(LivingEntity.class), this::selectLivingEntitiesInAOE, entities);

        for (LivingEntity entity : entities) {
            UUID uuid = entity.getUUID();
            currentEntities.add(uuid);
            if (this.livingEntitiesInsideAOE.add(uuid)) {
                if (entity instanceof ServerPlayer player) {
                    WoodlinEntityInteractionEvents.PLAYER_ENTER.invoker().onPlayerProximity(player, this);
                } else {
                    WoodlinEntityInteractionEvents.NONPLAYER_LIVING_ENTITY_ENTER.invoker().onNonPlayerLivingEntityProximity(entity, this);
                }
            }
            this.addCursedTarget(entity);
        }

        Iterator<UUID> iterator = this.livingEntitiesInsideAOE.iterator();
        while (iterator.hasNext()) {
            UUID uuid = iterator.next();
            if (!currentEntities.contains(uuid)) {
                Entity entity = level.getEntity(uuid);
                if (entity instanceof ServerPlayer player) {
                    WoodlinEntityInteractionEvents.PLAYER_ENTER.invoker().onPlayerProximity(player, this);

                } else if (entity instanceof LivingEntity livingEntity) {
                    WoodlinEntityInteractionEvents.NONPLAYER_LIVING_ENTITY_ENTER.invoker().onNonPlayerLivingEntityProximity(livingEntity, this);
                }
                iterator.remove();
            }
        }

        Iterator<UUID> iteratorForCursedEntities = this.cursedEntities.iterator();
        while (iteratorForCursedEntities.hasNext()) {
            UUID uuid = iteratorForCursedEntities.next();
            if (!currentEntities.contains(uuid)) {
                Entity entity = level.getEntity(uuid);
                if (entity instanceof LivingEntity livingEntity) {
                    if (EntityUtils.distanceSqBetweenMobAndMob(this, livingEntity) > woodlinContext.getDoubleOrThrow(WoodlinContext.WOODLIN_ABILITY_USE_RADIUS_SQ)) {
                        iteratorForCursedEntities.remove();
                    }
                }
            }
        }
    }

    private void checkIfAlerting(ServerLevel level) {
        Iterator<UUID> iterator = this.cursedEntities.iterator();
        while (iterator.hasNext()) {
            UUID uuid = iterator.next();
            Entity entity = level.getEntity(uuid);
            if (entity != null) {
                if (!entity.isAlive()) {
                    iterator.remove();
                } else {
                    Optional.ofNullable(entity.asLivingEntity()).ifPresent(livingEntity -> {
                        if (this.livingEntityNotCursedByWoodlins(livingEntity)) {
                            iterator.remove();
                        }
                    });
                }
            }
        }
        this.setAlerting(!this.cursedEntities.isEmpty());
    }

    // todo add special effects for other woodlins.
    private boolean livingEntityNotCursedByWoodlins(LivingEntity livingEntity) {
        return !livingEntity.hasEffect(MtsMobEffects.LEECH_OF_OAKIE);
    }

    protected final void tryToTame(Player player) {
        if (this.random.nextInt(10) == 0) {
            this.tame(player);
            this.setOrderedToSit(true);
            this.level().broadcastEntityEvent(this, EntityEvent.TAMING_SUCCEEDED);
        } else {
            this.spawnTamingFailedParticles();
        }
    }

    private <T extends LivingEntity> @NonNull List<T> getEntitiesInEnchantingRegion(ServerLevel level, Class<T> clazz) {
        List<T> entitiesInEnchantingRegion = Lists.newArrayList();
        level.getEntities(EntityTypeTest.forClass(clazz), this::selectLivingEntitiesInAOE, entitiesInEnchantingRegion);
        return entitiesInEnchantingRegion;
    }

    private void updateDisenchantingAnimation() {
        if (this.disenchantingAnimationState.isStarted() && this.disenchantingAnimationState.getTimeInMillis(this.tickCount) > 1000L) {
            this.disenchantingAnimationState.stop();
        }
    }

    private void updateIdleAnimation() {
        this.idleAnimationState.animateWhen(!isInWater() && !this.walkAnimation.isMoving(), this.tickCount);
    }

    private void updateTameAnimation() {
        if (this.tameAnimationState.isStarted() && this.tameAnimationState.getTimeInMillis(this.tickCount) > 1000L) {
            this.tameAnimationState.stop();
        }
    }

    private void updateEnchantingAnimation() {
        boolean shouldEnchant = this.isEnchanting() && !this.tameAnimationState.isStarted();
        if (shouldEnchant) {
            this.enchantingAnimationState.startIfStopped(tickCount);
        } else {
            this.enchantingAnimationState.stop();
        }
    }

    protected abstract void additionalEntityClientSideTick();

    protected final void updateAbilityUsageAnimationHelper(AnimationState abilityUsageAnimation) {
        if (this.isUsingAbility()) {
            abilityUsageAnimation.startIfStopped(tickCount);
        } else {
            abilityUsageAnimation.stop();
        }
    }

    protected abstract void addAdditionalEntityServerSideTick(ServerLevel level);

    protected final boolean isUsingAbility() {
        return this.isTame() && this.entityData.get(DATA_USING_ABILITY);
    }

    protected final void setUsingAbility(boolean ability) {
        this.entityData.set(DATA_USING_ABILITY, ability);
    }

    protected final boolean isDefending() {
        return this.entityData.get(DATA_DEFENDING);
    }

    public boolean isWarning() {
        return this.isDefending() && !this.isTame();
    }

    protected final void setAlerting(boolean defending) {
        this.entityData.set(DATA_DEFENDING, defending);
    }

    protected final void spawnHealingParticles() {
        ((ServerLevel) this.level()).sendParticles(ParticleTypes.HEART, this.getX(), this.getY() + this.getBbHeight() + 0.5d, this.getZ(), 2, 0.3d, 0.3d, 0.3d, 0.0);
    }

    protected final void spawnTamingFailedParticles() {
        ((ServerLevel) this.level()).sendParticles(ParticleTypes.SMOKE, this.getX(), this.getY() + this.getBbHeight() + 0.5d, this.getZ(), 2, 0.3d, 0.3d, 0.3d, 0.0);
    }

    public final boolean isEnchanting() {
        return this.isTame() && this.isInSittingPose();
    }

    public final boolean isOwnerInEnchantingRange(ServerPlayer player) {
        return this.isEnchanting() && this.isOwnedBy(player) && this.selectPlayerInEnchantingRegion(player);
    }

    protected final boolean selectPlayerInEnchantingRegion(ServerPlayer player) {
        return this.selectLivingEntitiesInAOE(player);
    }

    /**
     * By default, this method return false. Override this method to customize living entity selection.
     *
     * @param entity other living entities in the world.
     * @return true if the living entity meets selection criteria.
     */
    protected boolean selectLivingEntitiesInAOE(LivingEntity entity) {
        return false;
    }

    protected final WoodlinInteractableItemsBuilder woodlinInteractableItemsBuilder() {
        return new WoodlinInteractableItemsBuilder();
    }

    private void addCursedTarget(LivingEntity entity) {
        this.cursedEntities.add(entity.getUUID());
    }

    private void removeCursedTarget(LivingEntity entity) {
        this.cursedEntities.remove(entity.getUUID());
    }

    public WoodlinContext woodlinContext() {
        return this.woodlinContext;
    }

    /**
     * @author Mr. GodDavid
     * @since 11/13/2026 original code is from {@link OakieEntity oakie} class.
     * @since 11/22/2026 day of the abstraction this code.
     */
    public abstract class WoodlinCurseAttackerGoal extends Goal {

        private final Timer coolDownTimer = new Timer(60);
        private final Timer persistedTimer = new Timer(120);

        private @Nullable LivingEntity attacker;
        private int processAttackTimeStamp = Integer.MIN_VALUE;

        @Override
        public void start() {
            AbstractWoodlinEntity.this.setAlerting(true);
            this.coolDownTimer.reset();
            this.persistedTimer.reset();
            this.applyCurse();
        }

        @Override
        public void stop() {
            AbstractWoodlinEntity.this.setAlerting(false);
            if (attacker != null) {
                AbstractWoodlinEntity.this.removeCursedTarget(this.attacker);
            }
            this.attacker = null;
            this.coolDownTimer.reset();
            this.persistedTimer.reset();
        }

        @Override
        public void tick() {
            if (this.persistedTimer.pass(this::persistingCursing)) {
                if (this.attacker != null) {
                    this.attacker.removeEffect(this.getTypeOfPunishmentEffect());
                }
                return;
            }

            if (this.coolDownTimer.pass(Timer.Criterion.ALWAYS_TRUE)) {
                this.applyCurse();
                this.coolDownTimer.reset();
            }
        }

        private boolean persistingCursing() {
            return !this.isOwnedByPlayers()
                    && this.isValidAttacker(this.attacker)
                    && this.customPunishmentCriteria(this.attacker)
                    && this.attacker.hasEffect(this.getTypeOfPunishmentEffect());
        }

        protected abstract boolean customPunishmentCriteria(LivingEntity attacker);

        private void applyCurse() {
            if (this.attacker == null) return;
            if (!this.isValidAttacker(this.attacker) || !this.customPunishmentCriteria(this.attacker)) return;

            int amplifier = (this.attacker instanceof Player) ? 1 : 0;
            this.attacker.addEffect(this.getEffectOfPunishment(amplifier));
            AbstractWoodlinEntity.this.addCursedTarget(this.attacker);
        }

        private @NonNull MobEffectInstance getEffectOfPunishment(int amplifier) {
            return new MobEffectInstance(this.getTypeOfPunishmentEffect(), 300, amplifier, false, true, true);
        }

        protected @NonNull
        abstract Holder<MobEffect> getTypeOfPunishmentEffect();

        @Override
        public boolean canUse() {
            if (this.isOwnedByPlayers()) return false;
            LivingEntity lastAttacker = AbstractWoodlinEntity.this.getLastHurtByMob();
            if (!this.isValidAttacker(lastAttacker)) return false;

            int timeStamp = AbstractWoodlinEntity.this.getLastHurtMobTimestamp();
            if (timeStamp == this.processAttackTimeStamp) return false;
            if (!this.customPunishmentCriteria(lastAttacker)) return false;

            this.attacker = lastAttacker;
            this.processAttackTimeStamp = timeStamp;
            return true;
        }

        private boolean isValidAttacker(@Nullable LivingEntity attacker) {
            if (attacker == null || !attacker.isAlive()) return false;
            if (attacker.level() != AbstractWoodlinEntity.this.level()) return false;
            if (attacker instanceof Player arrogentPlayer) {
                return !arrogentPlayer.isSpectator() && !arrogentPlayer.isCreative();
            }
            return true;
        }

        private boolean isOwnedByPlayers() {
            return AbstractWoodlinEntity.this.getOwner() != null;
        }

        @Override
        public boolean canContinueToUse() {
            return this.persistingCursing();
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 11/3/2026
     */
    public abstract class WoodlinUseAbilityGoal extends Goal {

        private final float minNoticeDistance;
        private final float maxNoticeDistance;
        private final Timer abilityCooldownTimer = new Timer(60);
        protected @Nullable LivingEntity target;

        public WoodlinUseAbilityGoal(float noticeDistance, float maxNoticeDistance) {
            this.minNoticeDistance = noticeDistance;
            this.maxNoticeDistance = maxNoticeDistance;
        }

        @Override
        public void start() {
            AbstractWoodlinEntity.this.setUsingAbility(true);
        }

        @Override
        public void stop() {
            AbstractWoodlinEntity.this.setUsingAbility(false);
            this.target = null;
            this.abilityCooldownTimer.reset();
        }

        @Override
        public void tick() {
            if (this.abilityCooldownTimer.pass(() -> (this.target != null && this.isOwnerInNoticeRange(this.target)))) {
                this.abilityCooldownTimer.reset();
                this.registerAbilityUsageBehavior();
            }
        }

        protected abstract void registerAbilityUsageBehavior();

        @Override
        public boolean canUse() {
            this.findOwner();
            return AbstractWoodlinEntity.this.isTame() && this.metAbilityUsageBaseCriteria();
        }

        private void findOwner() {
            LivingEntity owner = AbstractWoodlinEntity.this.getOwner();
            this.target = (owner != null && this.isOwnerInNoticeRange(owner)) ? owner : null;
        }

        @Override
        public boolean canContinueToUse() {
            // note: at this point, the target is referencing to the target.
            return this.metAbilityUsageBaseCriteria() && this.isOwnerInNoticeRange(this.target) && AbstractWoodlinEntity.this.getOwner() == this.target;
        }

        private boolean metAbilityUsageBaseCriteria() {
            return this.target != null && this.target.isAlive() && this.customBaseCriteria();
        }

        protected abstract boolean customBaseCriteria();

        private boolean isOwnerInNoticeRange(LivingEntity owner) {
            double distanceSq = this.distanceBetweenWoodlinAndOwner(owner);
            return distanceSq >= this.minNoticeDistance * this.minNoticeDistance
                    && distanceSq <= this.maxNoticeDistance * this.maxNoticeDistance;
        }

        private double distanceBetweenWoodlinAndOwner(LivingEntity owner) {
            return AbstractWoodlinEntity.this.distanceToSqr(owner);
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 12/20/2026
     */
    private static class WoodlinFollowOwnerGoal extends Goal {

        private final TamableAnimal woodlin;
        private final PathNavigation navigation;
        private final double speedModifier;
        private final float startDistanceSq;
        private final float stopDistanceSq;
        private LivingEntity owner;
        private Timer recalcPathTimer = new Timer(10);

        public WoodlinFollowOwnerGoal(TamableAnimal woodlin, double speedModifier, float startDistance, float stopDistance) {
            this.woodlin = woodlin;
            this.navigation = woodlin.getNavigation();
            this.speedModifier = speedModifier;
            this.startDistanceSq = startDistance * startDistance;
            this.stopDistanceSq = stopDistance * stopDistance;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity owner = this.woodlin.getOwner();
            if (owner == null || owner.isSpectator()) return false;
            if (this.woodlin.isOrderedToSit()) return false;
            if (this.woodlin.getTarget() != null) return false;
            if (this.woodlin.distanceToSqr(owner) < this.startDistanceSq) return false;
            this.owner = owner;
            return true;
        }

        @Override
        public boolean canContinueToUse() {
            return this.owner != null
                    && this.owner.isAlive()
                    && !this.navigation.isDone()
                    && !this.woodlin.isOrderedToSit()
                    && this.woodlin.getTarget() == null
                    && this.woodlin.distanceToSqr(this.owner) > this.stopDistanceSq;
        }

        @Override
        public void tick() {
            if (this.owner == null) return;
            this.woodlin.getLookControl().setLookAt(this.owner, 10.0F, (float) this.woodlin.getMaxHeadXRot());
            if (this.woodlin.shouldTryTeleportToOwner()) {
                this.woodlin.tryToTeleportToOwner();
                if (this.woodlin.distanceToSqr(this.owner) <= this.stopDistanceSq) {
                    return;
                }
            }

            if (this.recalcPathTimer.pass(Timer.Criterion.ALWAYS_TRUE)) {
                this.recalcPathTimer.reset();
                this.navigation.moveTo(this.owner, this.speedModifier);
            }
        }

        @Override
        public void start() {
            this.recalcPathTimer.reset();
            this.navigation.moveTo(this.owner, this.speedModifier);
        }

        @Override
        public void stop() {
            this.owner = null;
            this.navigation.stop();
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 11/15/2026
     */
    protected static class WoodlinInteractableItemsBuilder {
        private @Nullable Item tame;
        private @Nullable Item healing;
        private @Nullable Item enchantmentToggler;

        public WoodlinInteractableItemsBuilder tame(Item tame) {
            this.tame = tame;
            return this;
        }

        public WoodlinInteractableItemsBuilder healing(Item healing) {
            this.healing = healing;
            return this;
        }

        public WoodlinInteractableItemsBuilder enchantmentToggler(Item enchantmentToggler) {
            this.enchantmentToggler = enchantmentToggler;
            return this;
        }

        public MtsElementSets.Trio<Item, Item, Item> build() {
            return new MtsElementSets.Trio<>(tame, healing, enchantmentToggler);
        }
    }
}
