package net.mrgoddavid.minecraftthestoriesmod.entity.content;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.RangedBowAttackGoal;
import net.minecraft.world.entity.monster.skeleton.WitherSkeleton;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.mrgoddavid.minecraftthestoriesmod.item.MtsItems;
import net.mrgoddavid.minecraftthestoriesmod.item.content.abstraction.MtsBowItem;
import net.mrgoddavid.minecraftthestoriesmod.utils.math.MathUtils;
import org.jspecify.annotations.Nullable;

/**
 * @author Mr. GodDavid
 * @since 12/23/2026
 */
@SuppressWarnings("NullableProblems")
public class WitherSkeletonArcher extends WitherSkeleton {

    private final WitherSkeletonArcherRangedBowAttackGoal bowGoal;

    public WitherSkeletonArcher(EntityType<? extends WitherSkeleton> type, Level level) {
        super(type, level);
        this.bowGoal = new WitherSkeletonArcher.WitherSkeletonArcherRangedBowAttackGoal(this, 1.0F, 20, 10);
        this.reassessWeaponGoal();
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        Item helmet = this.populateHelmet(random, difficulty);
        if (helmet != null) {
            this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(helmet));
        }

        Item chestplate = this.populateChestplate(random, difficulty);
        if (chestplate != null) {
            this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(chestplate));
        }

        this.setItemSlot(EquipmentSlot.MAINHAND,
                MathUtils.probability(0.4F) ? new ItemStack(MtsItems.WITHER_BOW) : new ItemStack(Items.BOW)
        );
    }

    private @Nullable Item populateChestplate(RandomSource random, DifficultyInstance difficulty) {
        float num = random.nextFloat();
        float specialMultiplier = difficulty.getSpecialMultiplier();
        if (num <= 0.25F * specialMultiplier) {
            return Items.GOLDEN_HELMET;

        } else if (0.25F * specialMultiplier < num && num <= 0.4F * specialMultiplier) {
            return random.nextBoolean() ? MtsItems.STRONG_AMETHYST_CHESTPLATE : Items.NETHERITE_CHESTPLATE;
        }
        return null;
    }

    private @Nullable Item populateHelmet(RandomSource random, DifficultyInstance difficulty) {
        float num = random.nextFloat();
        float specialMultiplier = difficulty.getSpecialMultiplier();
        if (num <= 0.125F * specialMultiplier) {
            return Items.GOLDEN_HELMET;

        } else if (0.125F * specialMultiplier < num && num <= 0.375F * specialMultiplier) {
            return random.nextBoolean() ? MtsItems.STRONG_RUBY_HELMET : Items.NETHERITE_HELMET;
        }
        return null;
    }

    @Override
    public void reassessWeaponGoal() {
        if (this.bowGoal == null) {
            super.reassessWeaponGoal();
            return;
        }

        this.goalSelector.removeGoal(this.meleeGoal);
        this.goalSelector.removeGoal(this.bowGoal);
        ItemStack usedWeapon = this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, MtsItems.WITHER_BOW));
        if (usedWeapon.is(MtsItems.WITHER_BOW)) {
            int minAttackInterval = this.getHardAttackInterval();
            if (this.level().getDifficulty() != Difficulty.HARD) {
                minAttackInterval = this.getAttackInterval();
            }
            this.bowGoal.setMinAttackInterval(minAttackInterval);
            this.goalSelector.addGoal(4, this.bowGoal);
        } else {
            this.goalSelector.addGoal(4, this.meleeGoal);
        }

    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;
        ItemStack bowItem = this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, MtsItems.WITHER_BOW));
        ItemStack projectile = this.getProjectile(bowItem);
        if (projectile.isEmpty()) return;
        AbstractArrow arrow = this.getArrow(projectile, power, bowItem);
        double xd = target.getX() - this.getX();
        double yd = target.getY(0.3333333333333333) - arrow.getY();
        double zd = target.getZ() - this.getZ();
        double distance = Math.sqrt(xd * xd + zd * zd);
        Projectile.spawnProjectileUsingShoot(arrow, serverLevel, projectile, xd, yd + distance * 0.2F, zd, 1.6F, 14 - serverLevel.getDifficulty().getId() * 4);
        this.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
    }

    @Override
    public boolean canUseNonMeleeWeapon(ItemStack item) {
        return (item.getItem() instanceof MtsBowItem) || super.canUseNonMeleeWeapon(item);
    }

    @Override
    protected AbstractArrow getArrow(ItemStack projectile, float power, @Nullable ItemStack firingWeapon) {
        if (firingWeapon != null && firingWeapon.is(MtsItems.WITHER_BOW)) {
            return ((MtsBowItem) MtsItems.WITHER_BOW).createArrowForMob(this.level(), this, firingWeapon, projectile);
        }
        return super.getArrow(projectile, power, firingWeapon);
    }

    /**
     * @author Mr. GodDavid
     * @since 12/24/2026
     */
    private class WitherSkeletonArcherRangedBowAttackGoal extends RangedBowAttackGoal<WitherSkeletonArcher> {

        public WitherSkeletonArcherRangedBowAttackGoal(WitherSkeletonArcher mob, double speedModifier, int attackIntervalMin, float attackRadius) {
            super(mob, speedModifier, attackIntervalMin, attackRadius);
        }

        @Override
        protected boolean isHoldingBow() {
            return WitherSkeletonArcher.this.isHolding(MtsItems.WITHER_BOW);
        }
    }
}
