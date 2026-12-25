package ctn.stonecraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import ctn.stonecraft.common.block.ScStoneChestBlock;
import ctn.stonecraft.common.block.ScStoneChestBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.Map;

public class ScStoneChestItemRenderer extends BlockEntityWithoutLevelRenderer {
	private final Map<Block, ScStoneChestBlockEntity> dummies = new HashMap<>();

	public ScStoneChestItemRenderer() {
		super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
	}

	@Override
	public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
	                         MultiBufferSource buffer, int packedLight, int packedOverlay) {
		if (!(stack.getItem() instanceof BlockItem blockItem)) {
			return;
		}
		Block block = blockItem.getBlock();
		if (!(block instanceof ScStoneChestBlock)) {
			return;
		}
		ScStoneChestBlockEntity dummy = this.dummies.computeIfAbsent(block,
				b -> new ScStoneChestBlockEntity(BlockPos.ZERO, b.defaultBlockState()));
		ScStoneChestRenderer.itemRenderer().render(dummy, 0.0F, poseStack, buffer, packedLight, packedOverlay);
	}
}