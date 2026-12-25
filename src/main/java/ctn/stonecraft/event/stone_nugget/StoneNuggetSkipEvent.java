package ctn.stonecraft.event.stone_nugget;

import ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.ICancellableEvent;

public abstract class StoneNuggetSkipEvent extends StoneNuggetEvent {
	private final Vec3       oldDeltaMovement;
	private final float      oldFloatHeight;
	private final Level      level;
	private final Vec3       movement;
	private final FluidState fluidState;
	private final Vec3       bottomPos;
	private final float      absPitch;
	private final Vec3       pos;

	public StoneNuggetSkipEvent(AbsStoneNuggetProjectile entity, Vec3 oldDeltaMovement, float oldFloatHeight,
			final Level level, Vec3 movement, FluidState fluidState, Vec3 bottomPos, float absPitch, Vec3 pos) {
		super(entity);
		this.oldDeltaMovement = oldDeltaMovement;
		this.oldFloatHeight   = oldFloatHeight;
		this.level            = level;
		this.movement         = movement;
		this.fluidState       = fluidState;
		this.bottomPos        = bottomPos;
		this.absPitch         = absPitch;
		this.pos              = pos;
	}

	public Vec3 getOldDeltaMovement() {
		return oldDeltaMovement;
	}

	public float getOldFloatHeight() {
		return oldFloatHeight;
	}

	public Level getLevel() {
		return level;
	}

	public Vec3 getMovement() {
		return movement;
	}

	public FluidState getFluidState() {
		return fluidState;
	}

	public Vec3 getBottomPos() {
		return bottomPos;
	}

	public float getAbsPitch() {
		return absPitch;
	}

	public Vec3 getPos() {
		return pos;
	}

	public static class Pre extends StoneNuggetSkipEvent implements ICancellableEvent {
		private Vec3  newDeltaMovement;
		private float newFloatHeight;

		public Pre(AbsStoneNuggetProjectile entity, Vec3 deltaMovement, float floatHeight,
				final Level level, Vec3 movement, FluidState fluidState, Vec3 bottomPos, float absPitch, Vec3 pos) {
			super(entity, deltaMovement, floatHeight, level, movement, fluidState, bottomPos, absPitch, pos);
			this.newDeltaMovement = deltaMovement;
			this.newFloatHeight   = floatHeight;
		}

		public Vec3 getNewDeltaMovement() {
			return newDeltaMovement;
		}

		public void setNewDeltaMovement(Vec3 newDeltaMovement) {
			this.newDeltaMovement = newDeltaMovement;
		}

		public float getNewFloatHeight() {
			return newFloatHeight;
		}

		public void setNewFloatHeight(float newFloatHeight) {
			this.newFloatHeight = newFloatHeight;
		}
	}

	public static class Post extends StoneNuggetSkipEvent {
		public Post(AbsStoneNuggetProjectile entity, Vec3 deltaMovement, float floatHeight,
				final Level level, Vec3 movement, FluidState fluidState, Vec3 bottomPos, float absPitch, Vec3 pos) {
			super(entity, deltaMovement, floatHeight, level, movement, fluidState, bottomPos, absPitch, pos);
		}
	}
}
