package org.cloudwarp.probablychests.entity.ai;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.Goal.Flag;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class PCMimicEscapeDangerGoal extends Goal {
   public static final int field_36271 = 1;
   protected final PathfinderMob mob;
   protected final double speed;
   protected double targetX;
   protected double targetY;
   protected double targetZ;
   protected boolean active;

   public PCMimicEscapeDangerGoal(PathfinderMob mob, double speed) {
      this.mob = mob;
      this.speed = speed;
      this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
   }

   public boolean canUse() {
      if (!this.isInDanger()) {
         return false;
      } else {
         BlockPos blockPos;
         if (this.mob.isOnFire() && (blockPos = this.locateClosestWater(this.mob.level(), this.mob, 5)) != null) {
            this.targetX = blockPos.getX();
            this.targetY = blockPos.getY();
            this.targetZ = blockPos.getZ();
            return true;
         } else {
            return this.findTarget();
         }
      }
   }

   protected boolean isInDanger() {
      return this.mob.getLastHurtByMob() != null || this.mob.isFreezing() || this.mob.isOnFire();
   }

   protected boolean findTarget() {
      Vec3 vec3d = DefaultRandomPos.getPos(this.mob, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.targetX = vec3d.x;
      this.targetY = vec3d.y;
      this.targetZ = vec3d.z;
      return true;
   }

   public boolean isActive() {
      return this.active;
   }

   public void start() {
      this.mob.getNavigation().moveTo(this.targetX, this.targetY, this.targetZ, this.speed);
      this.active = true;
   }

   public void stop() {
      this.active = false;
   }

   public boolean canContinueToUse() {
      return !this.mob.getNavigation().isDone();
   }

   @Nullable
   protected BlockPos locateClosestWater(BlockGetter world, Entity entity, int rangeX) {
      BlockPos blockPos = entity.blockPosition();
      return !world.getBlockState(blockPos).getCollisionShape(world, blockPos).isEmpty()
         ? null
         : (BlockPos)BlockPos.findClosestMatch(entity.blockPosition(), rangeX, 1, pos -> world.getFluidState(pos).is(FluidTags.WATER)).orElse(null);
   }
}
