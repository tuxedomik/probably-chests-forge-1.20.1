package org.cloudwarp.probablychests.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PCVoxelShapes {
   public static final VoxelShape POT_VOXELSHAPE = Shapes.join(
      Block.box(3.0, 12.0, 3.0, 13.0, 16.0, 13.0), Block.box(1.0, 0.0, 1.0, 15.0, 12.0, 15.0), BooleanOp.OR
   );
}
