package ctn.stonecraft.event.stone_nugget;

import ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.bus.api.ICancellableEvent;

public abstract class StoneNuggetOnHitEntityEvent extends StoneNuggetEvent {
	private final EntityHitResult oldResult;
	private final Level           oldLevel;
	private final Entity          oldBeHitEntity;
	private final double          oldMovementSpeed;
	private final Entity          oldOwner;
	private final float           oldHurt;
	private final DamageSource    oldDamageSource;
	private final int             oldImpactsCount;

	public StoneNuggetOnHitEntityEvent(AbsStoneNuggetProjectile entity, EntityHitResult result, Level level,
			Entity beHitEntity, double movementSpeed, Entity owner, float hurt,
			DamageSource damageSource, int impactsCount) {
		super(entity);
		this.oldResult        = result;
		this.oldLevel         = level;
		this.oldBeHitEntity   = beHitEntity;
		this.oldMovementSpeed = movementSpeed;
		this.oldOwner         = owner;
		this.oldHurt          = hurt;
		this.oldDamageSource  = damageSource;
		this.oldImpactsCount  = impactsCount;
	}

	public DamageSource getOldDamageSource() {
		return oldDamageSource;
	}

	public int getOldImpactsCount() {
		return oldImpactsCount;
	}

	public static class Pre extends StoneNuggetOnHitEntityEvent implements ICancellableEvent {
		private float        newHurt;
		private DamageSource newDamageSource;
		private int          newImpactsCount;

		public Pre(AbsStoneNuggetProjectile entity, EntityHitResult result, Level level, Entity beHitEntity,
				double movementSpeed, Entity owner, float hurt, DamageSource damageSource,
				int impactsCount) {
			super(entity, result, level, beHitEntity, movementSpeed, owner, hurt, damageSource, impactsCount);
			this.newHurt         = hurt;
			this.newDamageSource = damageSource;
			this.newImpactsCount = impactsCount;
		}

		public float getNewHurt() {
			return newHurt;
		}

		public void setNewHurt(float newHurt) {
			this.newHurt = newHurt;
		}

		public DamageSource getNewDamageSource() {
			return newDamageSource;
		}

		public void setNewDamageSource(DamageSource newDamageSource) {
			this.newDamageSource = newDamageSource;
		}

		public int getNewImpactsCount() {
			return newImpactsCount;
		}

		public void setNewImpactsCount(int newImpactsCount) {
			this.newImpactsCount = newImpactsCount;
		}
	}

	public static class Post extends StoneNuggetOnHitEntityEvent {
		public Post(AbsStoneNuggetProjectile entity, EntityHitResult result, Level level, Entity beHitEntity,
				double movementSpeed, Entity owner, float hurt, DamageSource damageSource,
				int impactsCount) {
			super(entity, result, level, beHitEntity, movementSpeed, owner, hurt, damageSource, impactsCount);
		}
	}

	public float getOldHurt() {
		return oldHurt;
	}

	public EntityHitResult getOldResult() {
		return oldResult;
	}

	public Level getOldLevel() {
		return oldLevel;
	}

	public Entity getOldBeHitEntity() {
		return oldBeHitEntity;
	}

	public double getOldMovementSpeed() {
		return oldMovementSpeed;
	}

	public Entity getOldOwner() {
		return oldOwner;
	}
}
