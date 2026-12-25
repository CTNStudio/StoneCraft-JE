package ctn.stonecraft.client.renderer;

import ctn.stonecraft.StoneCraft;
import ctn.stonecraft.common.block.ScStoneChestBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.ChestType;
import org.jetbrains.annotations.Nullable;

public class ScStoneChestRenderer extends ChestRenderer<ScStoneChestBlockEntity> {
	private static final String TEXTURE_PREFIX = "entity/chest/compressed_stone_chest_";
	@Nullable
	private static ScStoneChestRenderer itemRenderer;

	public ScStoneChestRenderer(BlockEntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	protected Material getMaterial(ScStoneChestBlockEntity blockEntity, ChestType chestType) {
		return new Material(Sheets.CHEST_SHEET, texture(blockEntity.getBlockState().getBlock(), chestType));
	}

	private static ResourceLocation texture(Block block, ChestType chestType) {
		String level = "lv1";
		String path = block.builtInRegistryHolder().key().location().getPath();
		int index = path.lastIndexOf("_lv");
		if (index >= 0) {
			level = "lv" + path.substring(index + 3);
		}
		String suffix = switch (chestType) {
			case LEFT -> "_left";
			case RIGHT -> "_right";
			default -> "";
		};
		return StoneCraft.path(TEXTURE_PREFIX + level + suffix);
	}

	public static ScStoneChestRenderer itemRenderer() {
		if (itemRenderer == null) {
			Minecraft minecraft = Minecraft.getInstance();
			BlockEntityRendererProvider.Context context = new BlockEntityRendererProvider.Context(
					minecraft.getBlockEntityRenderDispatcher(),
					minecraft.getBlockRenderer(),
					minecraft.getItemRenderer(),
					minecraft.getEntityRenderDispatcher(),
					minecraft.getEntityModels(),
					minecraft.font);
			itemRenderer = new ScStoneChestRenderer(context);
		}
		return itemRenderer;
	}
}