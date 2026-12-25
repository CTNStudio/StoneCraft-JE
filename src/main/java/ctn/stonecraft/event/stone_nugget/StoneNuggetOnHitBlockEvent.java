package ctn.stonecraft.event.stone_nugget;

import ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.bus.api.ICancellableEvent;

public abstract class StoneNuggetOnHitBlockEvent extends StoneNuggetEvent {
	private final BlockHitResult oldResult;
	private final Level          oldLevel;
	private final BlockPos       oldBlockpos;
	private final BlockState     oldBlockState;
	private final boolean        oldIsBreakable;
	private final int            oldImpactsCount;
	private final int            oldBouncesCount;

	public StoneNuggetOnHitBlockEvent(AbsStoneNuggetProjectile entity, BlockHitResult result,
			Level level, BlockPos blockpos, BlockState blockState,
			boolean isBreakable, int impactsCount, int bouncesCount) {
		super(entity);
		this.oldResult       = result;
		this.oldLevel        = level;
		this.oldBlockpos     = blockpos;
		this.oldBlockState   = blockState;
		this.oldIsBreakable  = isBreakable;
		this.oldImpactsCount = impactsCount;
		this.oldBouncesCount = bouncesCount;
	}

	public int getOldBouncesCount() {
		return oldBouncesCount;
	}

	public int getOldImpactsCount() {
		return oldImpactsCount;
	}

	public boolean isOldIsBreakable() {
		return oldIsBreakable;
	}

	public BlockState getOldBlockState() {
		return oldBlockState;
	}

	public BlockPos getOldBlockpos() {
		return oldBlockpos;
	}

	public Level getOldLevel() {
		return oldLevel;
	}

	public BlockHitResult getOldResult() {
		return oldResult;
	}

	public static class Pre extends StoneNuggetOnHitBlockEvent implements ICancellableEvent {
		private boolean newIsBreakable;
		private int     newImpactsCount;
		private int     newBouncesCount;

		public Pre(AbsStoneNuggetProjectile entity, BlockHitResult result, Level level, BlockPos blockpos, BlockState blockState, boolean isBreakable, int impactsCount, int bouncesCount) {
			super(entity, result, level, blockpos, blockState, isBreakable, impactsCount, bouncesCount);
			this.newIsBreakable  = isBreakable;
			this.newBouncesCount = bouncesCount;
			this.newImpactsCount = impactsCount;
		}

		public boolean isNewIsBreakable() {
			return newIsBreakable;
		}

		public void setNewIsBreakable(boolean newIsBreakable) {
			this.newIsBreakable = newIsBreakable;
		}

		public int getNewBouncesCount() {
			return newBouncesCount;
		}

		public void setNewBouncesCount(int newBouncesCount) {
			this.newBouncesCount = newBouncesCount;
		}

		public int getNewImpactsCount() {
			return newImpactsCount;
		}

		public void setNewImpactsCount(int newImpactsCount) {
			this.newImpactsCount = newImpactsCount;
		}
	}

	public static class Post extends StoneNuggetOnHitBlockEvent {

		public Post(AbsStoneNuggetProjectile entity, BlockHitResult result, Level level, BlockPos blockpos, BlockState blockState, boolean isBreakable, int impactsCount, int bouncesCount) {
			super(entity, result, level, blockpos, blockState, isBreakable, impactsCount, bouncesCount);
		}
	}
}
