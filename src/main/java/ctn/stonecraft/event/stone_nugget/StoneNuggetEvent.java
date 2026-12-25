package ctn.stonecraft.event.stone_nugget;

import ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile;
import net.neoforged.neoforge.event.entity.EntityEvent;

public abstract class StoneNuggetEvent extends EntityEvent {
	public StoneNuggetEvent(AbsStoneNuggetProjectile entity) {
		super(entity);
	}
}
