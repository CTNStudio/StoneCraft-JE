package ctn.stonecraft.init;

import ctn.stonecraft.common.entity.projectile.stone_arrow.StoneArrowEntity;
import ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile;
import ctn.stonecraft.common.entity.projectile.stone_nugget.BasicStoneNuggetProjectile;
import ctn.stonecraft.common.entity.projectile.stone_nugget.StoneNuggetProjectileBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.function.BiFunction;
import java.util.function.Supplier;

import static ctn.stonecraft.StoneCraft.SC_ID;

public class ScEntityTypes {
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(Registries.ENTITY_TYPE, SC_ID);

	public static final Supplier<EntityType<AbsStoneNuggetProjectile>> STONE_NUGGET =
			registerDefaultStoneNugget("stone_nugget", (entityType, level) ->
					new BasicStoneNuggetProjectile(new StoneNuggetProjectileBuilder(() -> ScItems.STONE_NUGGET.get()), entityType, level, null));

	public static final Supplier<EntityType<StoneArrowEntity>> STONE_ARROW =
			registerEntity("stone_arrow", EntityType.Builder
					.<StoneArrowEntity>of(StoneArrowEntity::new, MobCategory.MISC)
					.sized(0.25F, 0.25F)
					.clientTrackingRange(4)
					.updateInterval(20));

	private static <T extends AbsStoneNuggetProjectile> @NotNull Supplier<EntityType<T>> registerStoneNugget(
			String name, BiFunction<EntityType.Builder<T>, EntityType.EntityFactory<T>, EntityType.Builder<T>> function, EntityType.EntityFactory<T> factory) {
		return registerEntity(name, function.apply(EntityType.Builder.of(factory, MobCategory.MISC), factory)
				.clientTrackingRange(4)
				.updateInterval(10));
	}

	private static <T extends AbsStoneNuggetProjectile> @NotNull Supplier<EntityType<T>> registerDefaultStoneNugget(String name, EntityType.EntityFactory<T> factory) {
		return registerStoneNugget(name, (b, f) -> b.sized(0.25f, 0.15f), factory);
	}

	private static <I extends Entity> Supplier<EntityType<I>> registerEntity(final String name, final EntityType.Builder<I> sup) {
		return register(name, () -> sup.build(name));
	}

	private static <I extends EntityType<?>> DeferredHolder<EntityType<?>, I> register(final String name, final Supplier<? extends I> sup) {
		return ENTITY_TYPE.register(name, sup);
	}
}