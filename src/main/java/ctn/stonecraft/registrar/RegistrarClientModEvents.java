package ctn.stonecraft.registrar;

import ctn.stonecraft.client.renderer.ScStoneChestItemRenderer;
import ctn.stonecraft.client.renderer.ScStoneChestRenderer;
import ctn.stonecraft.init.ScBlockEntities;
import ctn.stonecraft.init.ScItems;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

import static ctn.stonecraft.StoneCraft.SC_ID;

@EventBusSubscriber(modid = SC_ID, value = Dist.CLIENT)
public class RegistrarClientModEvents {
	@SubscribeEvent
	public static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(ScBlockEntities.COMPRESSED_STONE_CHEST.get(), ScStoneChestRenderer::new);
	}

	@SubscribeEvent
	public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
		Item[] chestItems = new Item[ScItems.COMPRESSED_STONE_CHEST.size() + 1];
		chestItems[0] = ScItems.COMPRESSED_STONE_CHEST_LV0.get();
		for (int i = 0; i < ScItems.COMPRESSED_STONE_CHEST.size(); i++) {
			chestItems[i + 1] = ScItems.COMPRESSED_STONE_CHEST.get(i).get();
		}
		event.registerItem(new IClientItemExtensions() {
			private BlockEntityWithoutLevelRenderer renderer;

			@Override
			public BlockEntityWithoutLevelRenderer getCustomRenderer() {
				if (this.renderer == null) {
					this.renderer = new ScStoneChestItemRenderer();
				}
				return this.renderer;
			}
		}, chestItems);
	}
}