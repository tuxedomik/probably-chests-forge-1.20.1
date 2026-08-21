package org.cloudwarp.probablychests.block;

import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.DoubleBlockCombiner.Combiner;
import net.minecraft.world.level.block.DoubleBlockCombiner.NeighborCombineResult;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.cloudwarp.probablychests.ProbablyChests;
import org.cloudwarp.probablychests.block.entity.PCBaseChestBlockEntity;
import org.cloudwarp.probablychests.registry.PCItems;
import org.cloudwarp.probablychests.registry.PCProperties;
import org.cloudwarp.probablychests.registry.PCSounds;
import org.cloudwarp.probablychests.utils.PCChestState;
import org.cloudwarp.probablychests.utils.PCConfig;
import org.cloudwarp.probablychests.utils.PCLockedState;
import org.cloudwarp.probablychests.utils.PCMimicCreationUtils;
import org.cloudwarp.probablychests.utils.VoxelShaper;

public class PCChestBlock extends AbstractChestBlock<PCBaseChestBlockEntity> implements SimpleWaterloggedBlock {
   public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
   public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
   public static final EnumProperty<PCChestState> CHEST_STATE = PCProperties.PC_CHEST_STATE;
   public static final EnumProperty<PCLockedState> LOCKED_STATE = PCProperties.PC_LOCKED_STATE;
   protected static final VoxelShape SHAPE = Block.box(1.0, 0.0, 1.5, 15.0, 13.0, 14.5);
   protected static final Map<Direction, VoxelShape> SHAPES = VoxelShaper.generateRotations(SHAPE);
   private final PCChestTypes type;

   public PCChestBlock(Properties settings, PCChestTypes type) {
      super(settings, type::getBlockEntityType);
      this.registerDefaultState(
         (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(FACING, Direction.NORTH))
                  .setValue(WATERLOGGED, false))
               .setValue(CHEST_STATE, PCChestState.CLOSED))
            .setValue(LOCKED_STATE, PCLockedState.UNLOCKED)
      );
      this.type = type;
   }

   public static boolean isChestBlocked(LevelAccessor world, BlockPos pos) {
      return hasBlockOnTop(world, pos);
   }

   public static boolean isDry(BlockState state) {
      return !(Boolean)state.getValue(WATERLOGGED);
   }

   private static boolean hasBlockOnTop(BlockGetter world, BlockPos pos) {
      BlockPos blockPos = pos.above();
      return world.getBlockState(blockPos).isRedstoneConductor(world, blockPos);
   }

   public void attack(BlockState state, Level level, BlockPos pos, Player player) {
      if (!level.isClientSide) {
         if (!PCMimicCreationUtils.getChestBlockFromWorld(level, pos).isLocked) {
            PCMimicCreationUtils.tryMakeHostileMimic(level, pos, state, player, this.type);
         }
      }
   }

   public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
      return true;
   }

   public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, PathComputationType type) {
      return true;
   }

   public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
      if (!level.isClientSide) {
         if (entity instanceof Player player && !PCMimicCreationUtils.getChestBlockFromWorld(level, pos).isLocked) {
            PCMimicCreationUtils.tryMakeHostileMimic(level, pos, state, player, this.type);
         }
      }
   }

   public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return context instanceof EntityCollisionContext entityContext && entityContext.getEntity() != null && !(entityContext.getEntity() instanceof Player)
         ? Block.box(1.0, 0.0, 1.0, 15.0, 7.0, 15.0)
         : Block.box(1.0, 0.0, 1.0, 15.0, 15.0, 15.0);
   }

   public float defaultDestroyTime() {
      return this.stateDefinition.getProperty(PCProperties.PC_LOCKED_STATE.getName()).equals(PCLockedState.LOCKED) ? -1.0F : 2.0F;
   }

   public float getDestroyProgress(BlockState state, Player player, BlockGetter level, BlockPos pos) {
      float f = ((PCLockedState)state.getValue(PCProperties.PC_LOCKED_STATE)).equals(PCLockedState.LOCKED) ? -1.0F : 2.0F;
      if (f == -1.0F) {
         return 0.0F;
      }

      int i = player.hasCorrectToolForDrops(state) ? 30 : 100;
      return player.getDestroySpeed(state) / f / i;
   }

   public boolean unlockBlock(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
      PCBaseChestBlockEntity chest = PCMimicCreationUtils.getChestBlockFromWorld(world, pos);
      if (ProbablyChests.loadedConfig.chestSettings.enableLockedChestOwners && chest.owner != null && !player.getUUID().equals(chest.owner)) {
         PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.APPLY_LOCK2.get(), 1.0F);
         return false;
      }

      NonNullList<ItemStack> locks = NonNullList.create();
      ItemStack itemStack = player.getItemInHand(hand);
      if (chest.hasGoldLock && itemStack.is(PCItems.GOLD_KEY.get())) {
         chest.isLocked = false;
         PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.LOCK_UNLOCK.get(), 1.3F);
         if (chest.isNatural && !chest.hasBeenInteractedWith) {
            if (!player.getAbilities().instabuild) {
               itemStack.shrink(1);
               locks.add(new ItemStack(PCItems.GOLD_LOCK.get()));
               Containers.dropContents(world, pos, locks);
            }

            chest.hasGoldLock = false;
         }

         return true;
      } else if (chest.hasVoidLock && itemStack.is(PCItems.VOID_KEY.get())) {
         chest.isLocked = false;
         PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.LOCK_UNLOCK.get(), 1.3F);
         if (chest.isNatural && !chest.hasBeenInteractedWith) {
            if (!player.getAbilities().instabuild) {
               itemStack.shrink(1);
               locks.add(new ItemStack(PCItems.VOID_LOCK.get()));
               Containers.dropContents(world, pos, locks);
            }

            chest.hasVoidLock = false;
         }

         return true;
      } else if (chest.hasIronLock && itemStack.is(PCItems.IRON_KEY.get())) {
         chest.isLocked = false;
         PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.LOCK_UNLOCK.get(), 1.3F);
         if (chest.isNatural && !chest.hasBeenInteractedWith) {
            if (!player.getAbilities().instabuild) {
               itemStack.shrink(1);
               locks.add(new ItemStack(PCItems.IRON_LOCK.get()));
               Containers.dropContents(world, pos, locks);
            }

            chest.hasIronLock = false;
         }

         return true;
      } else {
         PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.APPLY_LOCK2.get(), 1.0F);
         return false;
      }
   }

   public boolean lockBlock(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
      PCBaseChestBlockEntity chest = PCMimicCreationUtils.getChestBlockFromWorld(world, pos);
      if (ProbablyChests.loadedConfig.chestSettings.enableLockedChestOwners && chest.owner != null && !player.getUUID().equals(chest.owner)) {
         return false;
      } else {
         ItemStack itemStack = player.getItemInHand(hand);
         if (chest.hasGoldLock && itemStack.is(PCItems.GOLD_KEY.get())) {
            chest.isLocked = true;
            PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.LOCK_UNLOCK.get(), 0.6F);
            return true;
         } else if (chest.hasVoidLock && itemStack.is(PCItems.VOID_KEY.get())) {
            chest.isLocked = true;
            PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.LOCK_UNLOCK.get(), 0.6F);
            return true;
         } else if (chest.hasIronLock && itemStack.is(PCItems.IRON_KEY.get())) {
            chest.isLocked = true;
            PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.LOCK_UNLOCK.get(), 0.6F);
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean addLockToBlock(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
      if (!ProbablyChests.loadedConfig.chestSettings.allowChestLocking) {
         return false;
      }

      PCBaseChestBlockEntity chest = PCMimicCreationUtils.getChestBlockFromWorld(world, pos);
      ItemStack itemStack = player.getItemInHand(hand);
      if (!chest.hasGoldLock && !chest.hasVoidLock && !chest.hasIronLock) {
         if (itemStack.is(PCItems.GOLD_LOCK.get()) && chest.type().equals(PCChestTypes.GOLD)) {
            chest.isLocked = true;
            chest.hasGoldLock = true;
            chest.owner = player.getUUID();
            if (!player.getAbilities().instabuild) {
               itemStack.shrink(1);
            }

            PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.APPLY_LOCK1.get(), 0.6F);
            return true;
         }

         if (itemStack.is(PCItems.VOID_LOCK.get()) && chest.type().equals(PCChestTypes.SHADOW)) {
            chest.isLocked = true;
            chest.hasVoidLock = true;
            chest.owner = player.getUUID();
            if (!player.getAbilities().instabuild) {
               itemStack.shrink(1);
            }

            PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.APPLY_LOCK1.get(), 0.6F);
            return true;
         }

         if (itemStack.is(PCItems.IRON_LOCK.get())) {
            chest.isLocked = true;
            chest.hasIronLock = true;
            chest.owner = player.getUUID();
            if (!player.getAbilities().instabuild) {
               itemStack.shrink(1);
            }

            PCBaseChestBlockEntity.playSound(world, pos, state, PCSounds.APPLY_LOCK1.get(), 0.6F);
            return true;
         }
      }

      return false;
   }

   public void lockBlockState(BlockState state, Level world, BlockPos pos) {
      world.setBlockAndUpdate(pos, (BlockState)state.setValue(PCProperties.PC_LOCKED_STATE, PCLockedState.LOCKED));
   }

   public void unlockBlockState(BlockState state, Level world, BlockPos pos) {
      world.setBlockAndUpdate(pos, (BlockState)state.setValue(PCProperties.PC_LOCKED_STATE, PCLockedState.UNLOCKED));
   }

   public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
      if (level.isClientSide) {
         return InteractionResult.SUCCESS;
      }

      PCBaseChestBlockEntity chest = PCMimicCreationUtils.getChestBlockFromWorld(level, pos);
      PCConfig config = ProbablyChests.loadedConfig;
      ItemStack itemStack = player.getItemInHand(hand);
      if (chest.isLocked) {
         if (this.unlockBlock(state, level, pos, player, hand, hit)) {
            this.unlockBlockState(state, level, pos);
            return InteractionResult.CONSUME;
         } else {
            return InteractionResult.FAIL;
         }
      } else {
         if (this.addLockToBlock(state, level, pos, player, hand, hit)) {
            this.lockBlockState(state, level, pos);
            return InteractionResult.CONSUME;
         }

         if (this.lockBlock(state, level, pos, player, hand, hit)) {
            this.lockBlockState(state, level, pos);
            return InteractionResult.CONSUME;
         }

         if (chest != null) {
            if (itemStack.is(PCItems.PET_MIMIC_KEY.get())
               && config.mimicSettings.allowPetMimics
               && !player.isShiftKeyDown()
               && PCMimicCreationUtils.tryMakePetMimic(level, pos, state, player, this.type)) {
               if (!player.isCreative()) {
                  itemStack.shrink(1);
               }

               return InteractionResult.CONSUME;
            }

            if (itemStack.is(PCItems.MIMIC_KEY.get())
               && !player.isShiftKeyDown()
               && !PCMimicCreationUtils.isSecretMimic(chest, level, pos, this.type)
               && level.getDifficulty() != Difficulty.PEACEFUL) {
               chest.isMimic = true;
               chest.isNatural = false;
               if (!player.isCreative()) {
                  itemStack.shrink(1);
               }

               return InteractionResult.CONSUME;
            }

            if (PCMimicCreationUtils.isSecretMimic(chest, level, pos, this.type)) {
               PCMimicCreationUtils.tryMakeHostileMimic(level, pos, state, player, this.type);
               return InteractionResult.SUCCESS;
            }
         }

         MenuProvider namedScreenHandlerFactory = this.getMenuProvider(state, level, pos);
         if (namedScreenHandlerFactory != null && player instanceof ServerPlayer && chest.canOpen(player)) {
            player.openMenu(namedScreenHandlerFactory);
            player.awardStat(this.getOpenStat());
         }

         return InteractionResult.CONSUME;
      }
   }

   protected Stat<ResourceLocation> getOpenStat() {
      return Stats.CUSTOM.get(Stats.OPEN_CHEST);
   }

   public boolean hasAnalogOutputSignal(BlockState state) {
      return true;
   }

   public int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
      return AbstractContainerMenu.getRedstoneSignalFromBlockEntity(level.getBlockEntity(pos));
   }

   public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
      if (!state.is(newState.getBlock())) {
         BlockEntity blockEntity = level.getBlockEntity(pos);
         PCBaseChestBlockEntity chest = PCMimicCreationUtils.getChestBlockFromWorld(level, pos);
         if (chest == null) {
            super.onRemove(state, level, pos, newState, movedByPiston);
         } else {
            if (!PCMimicCreationUtils.isSecretMimic(chest, level, pos, this.type)) {
               if (blockEntity instanceof Container inventory) {
                  Containers.dropContents(level, pos, inventory);
                  level.updateNeighbourForOutputSignal(pos, this);
               }
            } else {
               PCMimicCreationUtils.tryMakeHostileMimic(level, pos, state, null, this.type);
            }

            NonNullList<ItemStack> locks = NonNullList.create();
            if (chest.hasVoidLock) {
               locks.add(new ItemStack(PCItems.VOID_LOCK.get()));
            } else if (chest.hasGoldLock) {
               locks.add(new ItemStack(PCItems.GOLD_LOCK.get()));
            } else if (chest.hasIronLock) {
               locks.add(new ItemStack(PCItems.IRON_LOCK.get()));
            }

            if (!locks.isEmpty()) {
               Containers.dropContents(level, pos, locks);
            }

            super.onRemove(state, level, pos, newState, movedByPiston);
         }
      }
   }

   public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      PCBaseChestBlockEntity chest = PCMimicCreationUtils.getChestBlockFromWorld(level, pos);
      if (chest != null && stack.hasCustomHoverName()) {
         chest.setCustomName(stack.getHoverName());
      }
   }

   public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
      if (level.getBlockEntity(pos) instanceof PCBaseChestBlockEntity chest) {
         PCChestState current = chest.getChestState();
         if (current == PCChestState.OPEN) {
            chest.setChestState(PCChestState.OPENED);
         } else if (current == PCChestState.CLOSE) {
            chest.setChestState(PCChestState.CLOSED);
         }
      }
   }

   public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return SHAPES.get(state.getValue(FACING));
   }

   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
      return createTickerHelper(blockEntityType, this.getExpectedEntityType(), (world1, pos, state1, blockEntity) -> blockEntity.tick());
   }

   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return this.type.makeEntity(pos, state);
   }

   public RenderShape getRenderShape(BlockState state) {
      return RenderShape.ENTITYBLOCK_ANIMATED;
   }

   public BlockState getStateForPlacement(BlockPlaceContext context) {
      FluidState fluidState = context.getLevel().getFluidState(context.getClickedPos());
      return (BlockState)((BlockState)this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite()))
         .setValue(WATERLOGGED, fluidState.getType() == Fluids.WATER);
   }

   protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
      builder.add(new Property[]{FACING, WATERLOGGED, CHEST_STATE, LOCKED_STATE});
      super.createBlockStateDefinition(builder);
   }

   public FluidState getFluidState(BlockState state) {
      return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
   }

   public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
      if ((Boolean)state.getValue(WATERLOGGED)) {
         level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
      }

      return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
   }

   public BlockEntityType<? extends PCBaseChestBlockEntity> getExpectedEntityType() {
      return (BlockEntityType<? extends PCBaseChestBlockEntity>)this.blockEntityType.get();
   }

   public static Direction getFacing(BlockState state) {
      return (Direction)state.getValue(FACING);
   }

   public NeighborCombineResult<? extends ChestBlockEntity> combine(BlockState state, Level level, BlockPos pos, boolean override) {
      return Combiner::acceptNone;
   }
}
