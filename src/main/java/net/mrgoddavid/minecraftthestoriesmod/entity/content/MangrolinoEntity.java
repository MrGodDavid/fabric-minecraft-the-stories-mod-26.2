package net.mrgoddavid.minecraftthestoriesmod.entity.content;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.AbstractWoodlinEntity;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.PrimitiveShapedAOEWoodlin;
import net.mrgoddavid.minecraftthestoriesmod.entity.abstraction.WoodlinContext;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItems;
import net.mrgoddavid.minecraftthestoriesmod.utils.list.MtsElementSets;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

/**
 * @author Mr. GodDavid
 * @since 11/15/2026
 */
@SuppressWarnings({"SpellCheckingInspection", "resource", "NullableProblems", "ConstantValue", "RedundantIfStatement"})
public class MangrolinoEntity extends AbstractWoodlinEntity implements PrimitiveShapedAOEWoodlin<MangrolinoEntity> {

    public static final int SWIMMER_AND_WATER_BREATHING_RADIUS = 8;
    public final AnimationState aquaBuffAnimationState = new AnimationState();
    public final AnimationState swimAnimationState = new AnimationState();
    private boolean searchingForLand;

    public MangrolinoEntity(EntityType<MangrolinoEntity> type, Level level) {
        super(type, level);
        this.moveControl = new MangrolinoEntity.MangrolinoMoveControl<>(this);
        this.setPathfindingMalus(PathType.WATER, 0.0F);
    }

    public static AttributeSupplier.Builder createMtsEntityAttributes() {
        return Animal.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 5)
                .add(Attributes.MOVEMENT_SPEED, 0.20004D)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    /**
     * First one is item for taming woodlines; the second is used for healing; the third one is used for
     * enchanting/disenchanting.
     */
    @Override
    protected MtsElementSets.Trio<Item, Item, Item> registerWoodlinInteractableItems() {
        return super.woodlinInteractableItemsBuilder()
                .tame(Items.MANGROVE_PROPAGULE)
                .healing(Items.MANGROVE_LEAVES)
                .enchantmentToggler(MtsItems.MANGROVE_STICK)
                .build();
    }

    @Override
    protected @NonNull PathNavigation createNavigation(Level level) {
        return new AmphibiousPathNavigation(this, level);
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
    @Override
    protected void registerBehavioralGoals() {
        // NOTE: Exception for mangrolinos since they like water.
        this.goalSelector.addGoal(1, new MangrolinoEntity.MangrolinoGoesToWaterGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new MangrolinoEntity.MangrolinoGoesToLandGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new MangrolinoEntity.MangrolinoSwimUpGoal(this, 1.0D, this.level().getSeaLevel()));
        this.goalSelector.addGoal(7, new RandomSwimmingGoal(this, 1.0F, 20));
    }

    @Override
    protected WoodlinContext registerWoodlinContexts() {
        return WoodlinContext.builder()
                .woodlinAbilityUsageRadius(5D)
                .tamedAnimalPanicSpeedModifier(1.25D)
                .tamedAnimalFollowOwnerSpeedModifier(1.025D)
                .tamedAnimalFollowOwnerStartDistance(24.0F)
                .tamedAnimalFollowOwnerStopDistance(2.0F)
                .entityRandomlyLookDistance(4.0F)
                .woodlinForbiddenBiomeFleeSafeDistance(32.0F)
                .woodlinForbiddenBiomeFleeingWalkSpeedModifier(1.25D)
                .woodlinForbiddenBiomeFleeingSprintSpeedModifier(2.5D)
                .build();
    }

    @Override
    protected void handleAbilityUsageAnimation(EntityDataAccessor<?> accessor) {
        if (DATA_USING_ABILITY.equals(accessor)) {
            if (this.level().isClientSide()) {
                super.updateAbilityUsageAnimationHelper(this.aquaBuffAnimationState);
            }
        }
    }

    @Override
    protected void additionalEntityClientSideTick() {
        super.updateAbilityUsageAnimationHelper(this.aquaBuffAnimationState);
        if (this.isSwimming()) {
            this.swimAnimationState.startIfStopped(this.tickCount);
        } else {
            this.swimAnimationState.stop();
        }
    }

    @Override
    protected void addAdditionalEntityServerSideTick(ServerLevel level) {

    }

    @Override
    protected void travelInWater(Vec3 input, double baseGravity, boolean isFalling, double oldY) {
        if (this.isUnderWater() && this.wantsToSwim()) {
            this.moveRelative(0.01F, input);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9F));
        } else {
            super.travelInWater(input, baseGravity, isFalling, oldY);
        }
    }

    @Override
    public void updateSwimming() {
        if (!this.level().isClientSide()) {
            this.setSwimming(this.isEffectiveAi() && this.isUnderWater() && this.wantsToSwim());
        }
    }

    @Override
    public boolean isVisuallySwimming() {
        return this.isSwimming() && !this.isPassenger();
    }

    protected boolean closeToNextPos() {
        Path path = this.getNavigation().getPath();
        if (path != null) {
            BlockPos pos = path.getTarget();
            if (pos != null) {
                double sqrDistToNextPos = this.distanceToSqr(pos.getX(), pos.getY(), pos.getZ());
                if (sqrDistToNextPos < 4.0) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean wantsToSwim() {
        if (this.searchingForLand || this.isDeepUnderWater()) return true;
        LivingEntity target = this.getTarget();
        return target != null && target.isInWater();
    }

    private boolean isDeepUnderWater() {
        return this.isUnderWater() && this.getY() < this.level().getSeaLevel() - 3;
    }

    public void setSearchingForLand(final boolean searchingForLand) {
        this.searchingForLand = searchingForLand;
    }

    public boolean isSearchingForLand() {
        return this.searchingForLand;
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    protected boolean selectLivingEntitiesInAOE(LivingEntity entity) {
        return this.squareAOESelection(entity);
    }

    @Override
    public @NonNull MangrolinoEntity self() {
        return this;
    }

    /**
     * @author Mr. GodDavid
     * @since 12/20/2026
     */
    private static class MangrolinoGoesToLandGoal extends MoveToBlockGoal {

        private final MangrolinoEntity mangrolino;

        public MangrolinoGoesToLandGoal(final MangrolinoEntity mangrolino, final double speedModifier) {
            super(mangrolino, speedModifier, 8, 2);
            this.mangrolino = mangrolino;
        }

        @Override
        public boolean canUse() {
            return super.canUse()
                    && !this.mangrolino.level().isDarkOutside()
                    && this.mangrolino.isInWater()
                    && this.mangrolino.getY() >= this.mangrolino.level().getSeaLevel() - 3;
        }

        @Override
        public boolean canContinueToUse() {
            return super.canContinueToUse();
        }

        @SuppressWarnings("SimplifiableConditionalExpression")
        @Override
        protected boolean isValidTarget(LevelReader level, BlockPos pos) {
            BlockPos above = pos.above();
            boolean isEmptyForAboveTwoBlocks = level.isEmptyBlock(above) && level.isEmptyBlock(above.above());
            return isEmptyForAboveTwoBlocks
                    ? level.getBlockState(pos).entityCanStandOn(level, pos, this.mangrolino)
                    : false;
        }

        @Override
        public void start() {
            this.mangrolino.setSearchingForLand(false);
            super.start();
        }

        @Override
        public void stop() {
            super.stop();
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 12/20/2026
     */
    private static class MangrolinoGoesToWaterGoal extends Goal {

        private final PathfinderMob mob;
        private double wantedX;
        private double wantedY;
        private double wantedZ;
        private final double speedModifier;
        private final Level level;

        public MangrolinoGoesToWaterGoal(final PathfinderMob mob, final double speedModifier) {
            this.mob = mob;
            this.speedModifier = speedModifier;
            this.level = mob.level();
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!this.level.isDarkOutside()) return false;
            if (this.mob.isInWater()) return false;
            Vec3 waterPos = this.getWaterPos();
            if (waterPos == null) return false;
            this.wantedX = waterPos.x;
            this.wantedY = waterPos.y;
            this.wantedZ = waterPos.z;
            return true;
        }

        @Override
        public boolean canContinueToUse() {
            return !this.mob.getNavigation().isDone();
        }

        @Override
        public void start() {
            this.mob.getNavigation().moveTo(this.wantedX, this.wantedY, this.wantedZ, this.speedModifier);
        }

        private @Nullable Vec3 getWaterPos() {
            RandomSource random = this.level.getRandom();
            BlockPos pos = this.mob.blockPosition();
            for (int i = 0; i < 10; i++) {
                BlockPos randomPos = pos.offset(
                        random.nextInt(20) - 10,
                        2 - random.nextInt(8),
                        random.nextInt(20) - 10
                );
                if (this.level.getBlockState(randomPos).is(Blocks.WATER)) {
                    return Vec3.atBottomCenterOf(pos);
                }
            }
            return null;
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 12/20/2026
     */
    private static class MangrolinoMoveControl<T extends MangrolinoEntity> extends MoveControl<T> {

        public MangrolinoMoveControl(T mangrolino) {
            super(mangrolino);
        }

        @Override
        public void tick() {
            LivingEntity target = this.mob.getTarget();
            if (this.mob.wantsToSwim() && this.mob.isInWater()) {
                if ((target != null && target.getY() > this.mob.getY()) || this.mob.isSearchingForLand()) {
                    this.mob.setDeltaMovement(this.mob.getDeltaMovement().add(0.0, 0.002, 0.0));
                }

                if (this.operation != Operation.MOVE_TO || this.mob.getNavigation().isDone()) {
                    this.mob.setSpeed(0.0F);
                    return;
                }

                double xd = this.wantedX - this.mob.getX();
                double yd = this.wantedY - this.mob.getY();
                double zd = this.wantedZ - this.mob.getZ();
                double distance = Math.sqrt(xd * xd + yd * yd + zd * zd);
                if (distance < 1.0E-6) {
                    this.mob.setSpeed(0.0F);
                    return;
                }
                yd /= distance;
                float targetYRot = (float) (Mth.atan2(zd, xd) * Mth.RAD_TO_DEG) - 90.0F;
                this.mob.setYRot(this.rotlerp(this.mob.getYRot(), targetYRot, 90.0F));
                this.mob.yBodyRot = this.mob.getYRot();
                float targetSpeed = (float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
                float newSpeed = Mth.lerp(0.125F, this.mob.getSpeed(), targetSpeed);
                this.mob.setSpeed(newSpeed);
                this.mob.setDeltaMovement(
                        this.mob.getDeltaMovement().add(
                                newSpeed * xd * 0.005,
                                newSpeed * yd * 0.1,
                                newSpeed * zd * 0.005));
            } else {
                if (!this.mob.onGround()) {
                    this.mob.setDeltaMovement(this.mob.getDeltaMovement().add(0.0, -0.008, 0.0));
                }
                super.tick();
            }
        }
    }

    /**
     * @author Mr. GodDavid
     * @since 12/20/2026
     */
    private static class MangrolinoSwimUpGoal extends Goal {

        private final MangrolinoEntity mangrolino;
        private final double speedModifier;
        private final int seaLevel;
        private boolean stuck;

        public MangrolinoSwimUpGoal(MangrolinoEntity mangrolino, double speedModifier, int seaLevel) {
            this.mangrolino = mangrolino;
            this.speedModifier = speedModifier;
            this.seaLevel = seaLevel;
        }

        @Override
        public boolean canUse() {
            return !this.mangrolino.level().isDarkOutside()
                    && this.mangrolino.isInWater()
                    && this.mangrolino.getY() < this.seaLevel - 2;
        }

        @Override
        public boolean canContinueToUse() {
            return this.canUse() && !this.stuck;
        }

        @Override
        public void tick() {
            if (this.mangrolino.getY() < this.seaLevel - 1 && (this.mangrolino.getNavigation().isDone() || this.mangrolino.closeToNextPos())) {
                Vec3 nextPos = DefaultRandomPos.getPosTowards(
                        this.mangrolino, 4, 8, new Vec3(this.mangrolino.getX(), this.seaLevel - 1, this.mangrolino.getZ()), Mth.HALF_PI
                );
                if (nextPos == null) {
                    this.stuck = true;
                    return;
                }
                this.mangrolino.getNavigation().moveTo(nextPos.x, nextPos.y, nextPos.z, speedModifier);
            }
        }

        @Override
        public void start() {
            this.mangrolino.setSearchingForLand(true);
            this.stuck = false;
        }

        @Override
        public void stop() {
            this.mangrolino.setSearchingForLand(false);
        }
    }
}
