package ctn.stonecraft.common.item.stone_nugget;

import com.mojang.datafixers.util.Function4;
import ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile;
import ctn.stonecraft.common.entity.projectile.stone_nugget.StoneNuggetProjectileBuilder;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public abstract class AbsStoneNuggetItem extends Item implements ProjectileItem {
	private final float                                                                                             damage;
	private final float                                                                                             weight;
	private final double                                                                                            gravity;
	private       StoneNuggetProjectileBuilder                                                                      stoneNuggetProperties;
	private final Function<AbsStoneNuggetItem, StoneNuggetProjectileBuilder>                                        stoneNuggetPropertiesProvider;
	private final Function4<StoneNuggetProjectileBuilder, LivingEntity, Level, ItemStack, AbsStoneNuggetProjectile> playerProjectileFactory;
	private final Function4<StoneNuggetProjectileBuilder, Position, Level, ItemStack, AbsStoneNuggetProjectile>     positionProjectileFactory;

	public AbsStoneNuggetItem(Item.Properties properties, StoneNuggetBuilder stoneNuggetBuilder) {
		super(properties);
		this.damage                        = stoneNuggetBuilder.damage;
		this.weight                        = stoneNuggetBuilder.weight;
		this.gravity                       = stoneNuggetBuilder.gravity;
		this.stoneNuggetPropertiesProvider = stoneNuggetBuilder.snpProperties;
		this.playerProjectileFactory       = stoneNuggetBuilder.projectilePlayer;
		this.positionProjectileFactory     = stoneNuggetBuilder.projectilePosition;
		DispenserBlock.registerProjectileBehavior(this);
	}

	@Override
	public @NotNull Projectile asProjectile(@NotNull Level level, @NotNull Position pos, @NotNull ItemStack stack, @NotNull Direction direction) {
		@NotNull AbsStoneNuggetProjectile projectile = getProjectile(level, pos, null);
		projectile.setItem(stack);
		return projectile;
	}

	@Override
	public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
		ItemStack itemstack = player.getItemInHand(hand);
		level.playSound(
				null,
				player.getX(),
				player.getY(),
				player.getZ(),
				SoundEvents.SNOWBALL_THROW,
				SoundSource.NEUTRAL,
				0.5F,
				0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F)
		);
		if (!level.isClientSide) {
			AbsStoneNuggetProjectile projectile = createProjectile(level, player, itemstack, hand);
			level.addFreshEntity(projectile);
		}

		player.awardStat(Stats.ITEM_USED.get(this));
		itemstack.consume(1, player);
		return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
	}

	protected AbsStoneNuggetProjectile createProjectile(Level level, Player player, ItemStack itemstack, InteractionHand hand) {
		AbsStoneNuggetProjectile projectile = getProjectile(level, player, null);
		projectile.setItem(itemstack);
		float velocity = 1.5F;
		if (player.hasEffect(MobEffects.DAMAGE_BOOST)) {
			MobEffectInstance effect = player.getEffect(MobEffects.DAMAGE_BOOST);
			if (effect != null) {
				velocity += (effect.getAmplifier() + 1) * 0.05F;
			}
		}
		projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, velocity, getInaccuracy(velocity));
		return projectile;
	}

	protected float getInaccuracy(float velocity) {
		return 1.5f + 1 * (velocity * 0.1f);
	}

	public @NotNull AbsStoneNuggetProjectile getProjectile(@NotNull Level level, @NotNull LivingEntity shooter, @Nullable ItemStack weapon) {
		getStoneNuggetProperties();
		return playerProjectileFactory.apply(stoneNuggetProperties, shooter, level, weapon);
	}

	public @NotNull AbsStoneNuggetProjectile getProjectile(@NotNull Level level, @NotNull Position pos, @Nullable ItemStack weapon) {
		getStoneNuggetProperties();
		return positionProjectileFactory.apply(stoneNuggetProperties, pos, level, weapon);
	}

	private void getStoneNuggetProperties() {
		if (stoneNuggetProperties == null) {
			stoneNuggetProperties = stoneNuggetPropertiesProvider.apply(this);
		}
	}

	//region get方法

	public float getDamage() {
		return damage;
	}

	public float getWeight() {
		return weight;
	}

	public double getGravity() {
		return gravity;
	}
	//endregion
}
