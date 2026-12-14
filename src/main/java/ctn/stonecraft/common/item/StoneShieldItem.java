package ctn.stonecraft.common.item;

import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

/**
 * 石盾
 * <p>
 * 等级 0~5，二级起举盾挨打时对攻击者反伤，三级起附加控制效果
 */
public class StoneShieldItem extends Item implements Equipable {
	private final int level;

	public StoneShieldItem(Properties properties, int level) {
		super(properties.stacksTo(1));
		this.level = level;
	}

	public int getLevel() {
		return level;
	}

	@Override
	public @NotNull UseAnim getUseAnimation(@NotNull ItemStack stack) {
		return UseAnim.BLOCK;
	}

	@Override
	public int getUseDuration(@NotNull ItemStack stack, @NotNull LivingEntity entity) {
		return 72000;
	}

	@Override
	public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (player.getCooldowns().isOnCooldown(this)) {
			return InteractionResultHolder.fail(stack);
		}

		player.startUsingItem(hand);
		return InteractionResultHolder.consume(stack);
	}

	@Override
	public boolean canPerformAction(@NotNull ItemStack stack, @NotNull ItemAbility itemAbility) {
		return itemAbility == ItemAbilities.SHIELD_BLOCK;
	}

	@Override
	public @NotNull EquipmentSlot getEquipmentSlot() {
		return EquipmentSlot.OFFHAND;
	}

	@Override
	public boolean isEnchantable(@NotNull ItemStack stack) {
		return true;
	}

	@Override
	public int getEnchantmentValue() {
		return 15;
	}

	@Override
	public boolean hurtEnemy(@NotNull ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
		if (attacker.isUsingItem() && attacker.getUseItem() == stack && level >= 2) {
			RandomSource random = attacker.level().getRandom();
			float thornsDamage = switch (level) {
				case 2 -> 0.5f + random.nextFloat() * 1.5f;
				case 3 -> 1.0f + random.nextFloat() * 4.0f;
				case 4 -> 2.0f + random.nextFloat() * 5.0f;
				case 5 -> 3.0f + random.nextFloat() * 6.0f;
				default -> 0.0f;
			};

			if (thornsDamage > 0.0f) {
				target.hurt(attacker.damageSources().thorns(attacker), thornsDamage);
			}

			// 1.0.6 原样：控制效果施加在举盾者自身
			if (level >= 3 && attacker instanceof Player player) {
				int stunTicks = level * 20;
				player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, stunTicks, 0));
				player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, stunTicks, 0));

				int slowTicks = switch (level) {
					case 3 -> 80;
					case 4 -> 140;
					case 5 -> 200;
					default -> 0;
				};
				if (slowTicks > 0) {
					player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, slowTicks, 3));
				}
			}
		}

		return super.hurtEnemy(stack, target, attacker);
	}
}