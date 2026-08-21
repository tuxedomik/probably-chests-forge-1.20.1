package org.cloudwarp.probablychests.entity;

import java.util.EnumSet;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.Goal.Flag;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.EntityGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.cloudwarp.probablychests.block.PCChestTypes;
import org.cloudwarp.probablychests.entity.ai.MimicMoveControl;
import org.cloudwarp.probablychests.entity.ai.PCMeleeAttackGoal;
import org.cloudwarp.probablychests.entity.ai.PCMimicEscapeDangerGoal;
import org.cloudwarp.probablychests.registry.PCSounds;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.animation.Animation.LoopType;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class PCChestMimicPet extends PCTameablePetWithInventory implements GeoAnimatable, OwnableEntity {
   public static final RawAnimation IDLE = RawAnimation.begin().then("idle", LoopType.LOOP);
   public static final RawAnimation JUMP = RawAnimation.begin().then("jump", LoopType.PLAY_ONCE).then("flying", LoopType.LOOP);
   public static final RawAnimation CLOSE_SITTING = RawAnimation.begin().then("close", LoopType.PLAY_ONCE).then("sleeping", LoopType.LOOP);
   public static final RawAnimation CLOSE_STANDING = RawAnimation.begin().then("close", LoopType.PLAY_ONCE).then("standing", LoopType.LOOP);
   public static final RawAnimation OPENING = RawAnimation.begin().then("open", LoopType.PLAY_ONCE);
   public static final RawAnimation OPENED = RawAnimation.begin().then("opened", LoopType.LOOP);
   public static final RawAnimation SITTING = RawAnimation.begin().then("sleeping", LoopType.LOOP);
   public static final RawAnimation STANDING = RawAnimation.begin().then("standing", LoopType.LOOP);
   public static final RawAnimation FLYING = RawAnimation.begin().then("flying", LoopType.LOOP);
   public static final RawAnimation BITING = RawAnimation.begin().then("bite", LoopType.PLAY_ONCE);
   public static final RawAnimation LOW_WAG = RawAnimation.begin().then("lowWag", LoopType.LOOP);
   public static final RawAnimation FLYING_WAG = RawAnimation.begin().then("flyingWag", LoopType.LOOP);
   public static final RawAnimation IDLE_WAG = RawAnimation.begin().then("idleWag", LoopType.LOOP);
   public static final RawAnimation NO_WAG = RawAnimation.begin().then("noWag", LoopType.LOOP);
   private static final String MIMIC_CONTROLLER = "mimicController";
   private static final String TONGUE_CONTROLLER = "tongueController";
   public SimpleContainer inventory = new SimpleContainer(54);
   PCChestTypes type;
   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
   private boolean onGroundLastTick;
   private int jumpEndTimer = 10;
   private int spawnWaitTimer = 5;

   public PCChestMimicPet(EntityType<? extends PCTameablePetWithInventory> entityType, Level world) {
      super(entityType, world);
      this.type = PCChestTypes.NORMAL;
      this.noCulling = true;
      this.inventory.addListener(this);
      this.moveControl = new MimicMoveControl(this);
   }

   public static Builder createMobAttributes() {
      return LivingEntity.createLivingAttributes()
         .add(Attributes.FOLLOW_RANGE, 12.0)
         .add(Attributes.ATTACK_KNOCKBACK, 2.0)
         .add(Attributes.ATTACK_DAMAGE, 5.0)
         .add(Attributes.MOVEMENT_SPEED, 1.0)
         .add(Attributes.MAX_HEALTH, 50.0)
         .add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
   }

   protected void registerGoals() {
      this.goalSelector.addGoal(1, new PCTameablePetWithInventory.SwimmingGoal(this));
      this.goalSelector.addGoal(2, new PCChestMimicPet.SitGoal(this));
      this.goalSelector.addGoal(5, new PCMeleeAttackGoal(this, 1.0, true));
      this.goalSelector.addGoal(6, new PCTameablePetWithInventory.FollowOwnerGoal(this, 1.0, 5.0F, 2.0F, false));
      this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
      this.targetSelector.addGoal(3, new HurtByTargetGoal(this, new Class[0]).setAlertOthers(new Class[0]));
      this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
      this.targetSelector.addGoal(8, new ResetUniversalAngerTargetGoal(this, true));
      this.targetSelector.addGoal(4, new NearestAttackableTargetGoal(this, Player.class, 10, true, false, this::isAngryAt));
   }

   public EntityGetter level() {
      return null;
   }

   @Override
   public boolean isFood(ItemStack stack) {
      return false;
   }

   @Override
   public InteractionResult mobInteract(Player player, InteractionHand hand) {
      return super.mobInteract(player, hand);
   }

   private <E extends GeoAnimatable> PlayState chestMovement(AnimationState<E> state) {
      AnimationController<E> controller = state.getController();
      int mimicState = this.getMimicState();
      controller.setAnimationSpeed(1.0);

      RawAnimation animation = switch (mimicState) {
         case 1 -> {
            controller.setTransitionLength(2);
            yield FLYING;
         }
         case 2 -> {
            controller.setTransitionLength(6);
            if (this.getIsOpenState()) {
               yield OPENED;
            } else if (this.isInSittingPose()) {
               yield SITTING;
            } else {
               yield STANDING;
            }
         }
         case 3 -> {
            controller.setAnimationSpeed(2.0);
            controller.setTransitionLength(6);
            yield JUMP;
         }
         case 4 -> {
            controller.setAnimationSpeed(1.5);
            controller.setTransitionLength(2);
            yield BITING;
         }
         default -> STANDING;
      };
      if (controller.getCurrentRawAnimation() != animation) {
         controller.forceAnimationReset();
         controller.setAnimation(animation);
      }

      return PlayState.CONTINUE;
   }

   private <E extends GeoAnimatable> PlayState tongueMovement(AnimationState<E> state) {
      AnimationController<E> controller = state.getController();
      int mimicState = this.getMimicState();
      controller.setAnimationSpeed(1.0);
      RawAnimation animation = null;
      switch (mimicState) {
         case 1:
            controller.setTransitionLength(2);
            animation = FLYING_WAG;
            break;
         case 2:
            controller.setTransitionLength(6);
            if (this.getIsOpenState()) {
               animation = IDLE_WAG;
            } else if (this.isInSittingPose()) {
               animation = NO_WAG;
            } else {
               animation = LOW_WAG;
            }
            break;
         case 3:
            controller.setAnimationSpeed(2.0);
            animation = FLYING_WAG;
         case 4:
      }

      if (animation != null && controller.getCurrentRawAnimation() != animation) {
         controller.setAnimation(animation);
      }

      return PlayState.CONTINUE;
   }

   public void registerControllers(ControllerRegistrar controllers) {
      controllers.add(new AnimationController[]{new AnimationController(this, "mimicController", 0, this::chestMovement)});
      controllers.add(new AnimationController[]{new AnimationController(this, "tongueController", 0, this::tongueMovement)});
   }

   public AnimatableInstanceCache getAnimatableInstanceCache() {
      return this.cache;
   }

   public double getTick(Object entity) {
      return this.tickCount;
   }

   protected void jumpFromGround() {
      Vec3 vec3d = this.getDeltaMovement();
      LivingEntity target = this.getTarget();
      double jumpStrength;
      if (this.isFollowingOwner) {
         jumpStrength = 1.0;
      } else if (target != null && target.isAlive()) {
         double yDiff = target.getY() - this.getY();
         yDiff = Math.min(yDiff, 10.0);
         if (yDiff <= 0.0) {
            jumpStrength = 1.0;
         } else {
            jumpStrength = yDiff / 3.5 + 1.0;
         }

         jumpStrength = Math.min(jumpStrength, 3.0);
      } else {
         jumpStrength = 1.0;
      }

      this.setDeltaMovement(vec3d.x, this.getJumpPower() * jumpStrength, vec3d.z);
      this.hasImpulse = true;
      if (this.onGround() && this.jumpEndTimer <= 0) {
         this.jumpEndTimer = 10;
         this.setMimicState(3);
      }
   }

   private void alertNearbyMimics(LivingEntity target) {
      if (target != null) {
         double range = 16.0;

         for (PCChestMimicPet mimic : this.level()
            .getEntitiesOfClass(PCChestMimicPet.class, this.getBoundingBox().inflate(range), e -> e != this && e.isTame() && e.getOwner() == this.getOwner())) {
            if (!mimic.isOrderedToSit() && mimic.wantsToAttack(target, this.getOwner()) && mimic.getTarget() == null) {
               mimic.setTarget(target);
            }
         }
      }
   }

   @Override
   public int getTicksUntilNextJump() {
      return 10;
   }

   public void aiStep() {
      super.aiStep();
      if (!this.level().isClientSide) {
         this.updatePersistentAnger((ServerLevel)this.level(), true);
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (!this.level().isClientSide()) {
         if (this.tickCount % 100 == 0) {
            this.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0, true, false));
         }

         LivingEntity owner = this.getOwner();
         if (owner != null && !this.getIsAbandoned()) {
            double distSq = this.distanceToSqr(owner);
            boolean isFar = distSq > 144.0;
            boolean isUnderwater = this.isUnderWater();
            boolean stuckUnderwater = isUnderwater && this.getNavigation().isDone() && this.getDeltaMovement().lengthSqr() < 0.01;
            boolean busy = this.isOrderedToSit() || this.getTarget() != null;
            if (!busy) {
               if (isFar) {
                  this.tryTeleportNearOwner(owner);
               } else if (stuckUnderwater && this.tickCount % 40 == 0) {
                  this.tryTeleportNearOwner(owner);
               }
            }
         }

         if (this.jumpEndTimer >= 0) {
            this.jumpEndTimer--;
         }

         if (this.biteAnimationTimer > 0) {
            this.biteAnimationTimer--;
         }

         if (this.onGround()) {
            if (!this.onGroundLastTick) {
               this.playSound(this.getLandingSound(), this.getSoundVolume(), ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) / 0.8F);
            }

            if (this.biteAnimationTimer <= 0) {
               this.setMimicState(2);
            }
         } else if (this.getMimicState() != 3) {
            if (this.spawnWaitTimer > 0) {
               this.spawnWaitTimer--;
            } else {
               this.setMimicState(1);
            }
         }

         this.onGroundLastTick = this.onGround();
         if (this.getIsAbandoned()) {
            this.setMimicState(2);
         }
      }
   }

   private void tryTeleportNearOwner(LivingEntity owner) {
      Vec3 ownerPos = owner.position();
      double offsetX = this.random.nextIntBetweenInclusive(-2, 2);
      double offsetZ = this.random.nextIntBetweenInclusive(-2, 2);
      this.moveTo(ownerPos.x + offsetX, ownerPos.y, ownerPos.z + offsetZ, this.getYRot(), this.getXRot());
      this.getNavigation().stop();
   }

   @Override
   protected boolean shouldDespawnInPeaceful() {
      return false;
   }

   @Override
   public void addAdditionalSaveData(CompoundTag compound) {
      super.addAdditionalSaveData(compound);
      compound.putBoolean("wasOnGround", this.onGroundLastTick);
   }

   @Override
   public void readAdditionalSaveData(CompoundTag compound) {
      super.readAdditionalSaveData(compound);
      this.onGroundLastTick = compound.getBoolean("wasOnGround");
   }

   @Nullable
   @Override
   public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
      return null;
   }

   @Override
   protected void defineSynchedData() {
      this.entityData.define(this.getMimicStateVariable(), 2);
      super.defineSynchedData();
   }

   public boolean doHurtTarget(Entity target) {
      boolean bl = target.hurt(this.damageSources().mobAttack(this), (int)this.getAttributeValue(Attributes.ATTACK_DAMAGE));
      if (bl) {
         this.playSound(PCSounds.MIMIC_BITE, this.getSoundVolume(), 1.5F + this.getPitchOffset(0.2F));
         this.doEnchantDamageEffects(this, target);
         if (target instanceof LivingEntity living) {
            this.alertNearbyMimics(living);
         }
      }

      return bl;
   }

   @Override
   protected SoundEvent getHurtSound() {
      return null;
   }

   public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
      if (target instanceof Ghast && !this.getIsAbandoned()) {
         return false;
      } else if (target instanceof PCChestMimicPet mimic) {
         return !mimic.isTame() || mimic.getOwner() != owner;
      } else {
         return target instanceof Player && owner instanceof Player && !((Player)owner).canHarmPlayer((Player)target)
            ? false
            : !(target instanceof TamableAnimal) || !((TamableAnimal)target).isTame();
      }
   }

   public boolean hurt(DamageSource source, float amount) {
      if (this.isInvulnerableTo(source)) {
         return false;
      }

      Entity attacker = source.getEntity();
      if (!this.level().isClientSide && source.is(DamageTypes.DROWN) && !this.isOrderedToSit() && this.getOwner() != null) {
         LivingEntity owner = this.getOwner();
         double offsetX = this.random.nextIntBetweenInclusive(-2, 2);
         double offsetZ = this.random.nextIntBetweenInclusive(-2, 2);
         this.moveTo(owner.getX() + offsetX, owner.getY(), owner.getZ() + offsetZ, this.getYRot(), this.getXRot());
         this.getNavigation().stop();
      }

      if (!this.level().isClientSide) {
         if (!this.isOrderedToSit()) {
            this.setMimicState(2);
         }

         if (attacker instanceof LivingEntity living) {
            if (!this.isOrderedToSit() && this.wantsToAttack(living, this.getOwner())) {
               this.setTarget(living);
            }

            for (PCChestMimicPet mimic : this.level()
               .getEntitiesOfClass(PCChestMimicPet.class, this.getBoundingBox().inflate(16.0), e -> e.isTame() && e.getOwner() == this.getOwner())) {
               if (!mimic.isOrderedToSit() && mimic.wantsToAttack(living, this.getOwner())) {
                  mimic.setTarget(living);
               }
            }
         }
      }

      if (attacker != null && !(attacker instanceof Player) && !(attacker instanceof AbstractArrow)) {
         amount = (amount + 1.0F) / 2.0F;
      }

      return super.hurt(source, amount);
   }

   public boolean canBeLeashed(Player player) {
      return false;
   }

   class PetMimicEscapeDangerGoal extends PCMimicEscapeDangerGoal {
      public PetMimicEscapeDangerGoal(double speed) {
         super(PCChestMimicPet.this, speed);
      }

      @Override
      protected boolean isInDanger() {
         return this.mob.isFreezing() || this.mob.isOnFire();
      }
   }

   static class SitGoal extends Goal {
      private final PCChestMimicPet mimic;

      public SitGoal(PCChestMimicPet mimic) {
         this.mimic = mimic;
         this.setFlags(EnumSet.of(Flag.JUMP, Flag.MOVE));
      }

      public boolean canContinueToUse() {
         return this.mimic.isOrderedToSit();
      }

      public boolean canUse() {
         if (!this.mimic.isTame()) {
            return false;
         } else if (this.mimic.isInWaterOrBubble()) {
            return false;
         } else if (!this.mimic.onGround()) {
            return false;
         } else {
            LivingEntity owner = this.mimic.getOwner();
            if (owner == null) {
               return true;
            } else {
               return this.mimic.distanceToSqr(owner) < 144.0 && owner.getLastHurtByMob() != null ? false : this.mimic.isOrderedToSit();
            }
         }
      }

      public void start() {
         this.mimic.getNavigation().stop();
         this.mimic.setInSittingPose(true);
      }

      public void stop() {
         this.mimic.setInSittingPose(false);
      }
   }
}
