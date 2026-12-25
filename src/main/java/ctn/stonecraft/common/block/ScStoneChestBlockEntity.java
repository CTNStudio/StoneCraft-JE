package ctn.stonecraft.common.block;

import ctn.stonecraft.init.ScBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ScStoneChestBlockEntity extends ChestBlockEntity {
	public ScStoneChestBlockEntity(BlockPos pos, BlockState state) {
		super(ScBlockEntities.COMPRESSED_STONE_CHEST.get(), pos, state);
	}

	@Override
	protected Component getDefaultName() {
		return Component.translatable(getBlockState().getBlock().getDescriptionId());
	}
}