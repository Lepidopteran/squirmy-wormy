package dancesaurus.squirmy_wormy;

import dancesaurus.squirmy_wormy.block.CanOfWormsBlock;
import dancesaurus.squirmy_wormy.platform.LazyResource;
import dancesaurus.squirmy_wormy.platform.Services;
import dancesaurus.squirmy_wormy.platform.VanillaTab;
import dancesaurus.squirmy_wormy.registries.VanillaTabModifications;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class ModBlocks {
	public static final LazyResource <Block> CAN_OF_WORMS = Services.PLATFORM.registerBlockWithItem(
			() -> new CanOfWormsBlock(BlockBehaviour.Properties.copy(Blocks.STONE).noOcclusion()),
			"can_of_worms"
	);

	public static void initialize() {
		VanillaTabModifications.addItemTo(CAN_OF_WORMS,VanillaTab.FUNCTIONAL_BLOCKS);
	}

	private static boolean always(BlockState state, BlockGetter level, BlockPos pos) {
		return true;
	}

	public static void registerFlammableBlocks() {
	}
}
