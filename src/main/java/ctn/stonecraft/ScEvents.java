package ctn.stonecraft;

import ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile;
import ctn.stonecraft.event.stone_nugget.StoneNuggetOnHitBlockEvent;
import ctn.stonecraft.event.stone_nugget.StoneNuggetOnHitEntityEvent;
import ctn.stonecraft.event.stone_nugget.StoneNuggetSkipEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.NotNull;

public class ScEvents {
	//region 石粒投射物事件

	public static StoneNuggetSkipEvent.Pre stoneNuggetSkipPre(AbsStoneNuggetProjectile projectile, Level level, Vec3 movement, FluidState fluidState, Vec3 bottomPos, float absPitch, Vec3 pos, Vec3 deltaMovement, float floatHeight) {
		return NeoForge.EVENT_BUS.post(new StoneNuggetSkipEvent.Pre(projectile, deltaMovement, floatHeight, level, movement, fluidState, bottomPos, absPitch, pos));
	}

	public static void stoneNuggetSkipPost(Level level, Vec3 movement, FluidState fluidState, Vec3 bottomPos, float absPitch, Vec3 pos, Vec3 deltaMovement, float floatHeight, AbsStoneNuggetProjectile absStoneNuggetProjectile) {
		NeoForge.EVENT_BUS.post(new StoneNuggetSkipEvent.Post(absStoneNuggetProjectile, deltaMovement, floatHeight, level, movement, fluidState, bottomPos, absPitch, pos));
	}

	public static StoneNuggetOnHitBlockEvent.Pre stoneNuggetOnHitBlockPre(AbsStoneNuggetProjectile projectile, @NotNull BlockHitResult result, Level level, BlockPos blockpos, BlockState blockState, boolean isBreakable, int impactsCount, int bouncesCount) {
		return NeoForge.EVENT_BUS.post(new StoneNuggetOnHitBlockEvent.Pre(projectile, result, level, blockpos, blockState, isBreakable, impactsCount, bouncesCount));
	}

	public static void stoneNuggetOnHitBlockPost(@NotNull BlockHitResult result, Level level, BlockPos blockpos, BlockState blockState, boolean isBreakable, AbsStoneNuggetProjectile absStoneNuggetProjectile, int impactsCount, int bouncesCount) {
		NeoForge.EVENT_BUS.post(new StoneNuggetOnHitBlockEvent.Post(absStoneNuggetProjectile, result, level, blockpos, blockState, isBreakable, impactsCount, bouncesCount));
	}

	public static StoneNuggetOnHitEntityEvent.Pre stoneNuggetOnHitEntityPre(AbsStoneNuggetProjectile projectile, @NotNull EntityHitResult result, Level level, Entity entity, double movementSpeed, Entity owner, float hurt, DamageSource damageSource, int impactsCount) {
		return NeoForge.EVENT_BUS.post(new StoneNuggetOnHitEntityEvent.Pre(projectile, result, level, entity, movementSpeed, owner, hurt, damageSource, impactsCount));
	}

	public static void stoneNuggetOnHitEntityPost(@NotNull EntityHitResult result, Level level, Entity entity, double movementSpeed, Entity owner, float hurt, DamageSource damageSource, AbsStoneNuggetProjectile absStoneNuggetProjectile, int impactsCount) {
		NeoForge.EVENT_BUS.post(new StoneNuggetOnHitEntityEvent.Post(absStoneNuggetProjectile, result, level, entity, movementSpeed, owner, hurt, damageSource, impactsCount));
	}
	//endregion
}
