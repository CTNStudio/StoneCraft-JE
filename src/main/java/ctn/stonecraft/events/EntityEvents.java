package ctn.stonecraft.events;

import ctn.stonecraft.init.ScEnchantments;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.event.entity.EntityInvulnerabilityCheckEvent;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;

import static ctn.stonecraft.datagen.ScTags.ScBlocks.STONE_BUFFER_EFFECT_BLOCKS;

@EventBusSubscriber
public class EntityEvents {
	@SubscribeEvent
	public static void fallingDamage(EntityInvulnerabilityCheckEvent event) {
		DamageSource source = event.getSource();
		if (!source.is(DamageTypeTags.IS_FALL)) {
			return;
		}
		if (!(event.getEntity() instanceof LivingEntity livingEntity)) {
			return;
		}
		Level level = livingEntity.level();

		BlockState blockState = level.getBlockState(livingEntity.getOnPos());
		if (!blockState.is(STONE_BUFFER_EFFECT_BLOCKS)) {
			return;
		}

		ItemStack boots = livingEntity.getItemBySlot(EquipmentSlot.FEET);

		RegistryAccess registryAccess = level.registryAccess();
		Holder<Enchantment> enchantment = registryAccess.holderOrThrow(ScEnchantments.STONE_BUFFER);
		if (boots.getEnchantmentLevel(enchantment) < 1) {
			return;
		}

		event.setInvulnerable(true);
	}

  public static void onEntityAttackEvent(AttackEntityEvent event) {
    // TODO 实体攻击被石化的生物时，如果不适用剑，镐，斧，将会有伤害减免（局部石化时）或免疫（完全石化时）。
  }

}
