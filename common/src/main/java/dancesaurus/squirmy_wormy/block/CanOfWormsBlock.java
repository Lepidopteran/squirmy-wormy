package dancesaurus.squirmy_wormy.block;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.stream.Stream;

public class CanOfWormsBlock extends FallingBlock {
	private static final VoxelShape SHAPE = Stream.of(
			Block.box(5, 0.5, 5, 11, 8, 11),
			Block.box(4.75, 7.25, 4.75, 11.25, 8.25, 11.25),
			Block.box(4.75, 0, 4.75, 11.25, 1, 11.25)
	).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();

	@Override
	@ParametersAreNonnullByDefault
	@MethodsReturnNonnullByDefault
	@SuppressWarnings("deprecation")
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	@ParametersAreNonnullByDefault
	@MethodsReturnNonnullByDefault
	@SuppressWarnings("deprecation")
	public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	@ParametersAreNonnullByDefault
	@MethodsReturnNonnullByDefault
	@SuppressWarnings("deprecation")
	public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return !level.isEmptyBlock(pos.below()) && !level.getBlockState(pos.below()).is(this);
	}

	public CanOfWormsBlock(Properties properties) {
		super(properties);
	}
}
