package ctn.stonecraft.common.item.slingshot;

public final class SlingshotBuilder {
	int   chargingTime     = 20;
	float damageMultiplier = 1.0f;
	float damageBonus      = 0f;
	float speedBonus       = 0.0f;

	public SlingshotBuilder() {
	}

	public SlingshotBuilder chargingTime(int chargingTime) {
		this.chargingTime = chargingTime;
		return this;
	}

	public SlingshotBuilder damageMultiplier(float damageMultiplier) {
		this.damageMultiplier = damageMultiplier;
		return this;

	}

	public SlingshotBuilder speedBonus(float speedBonus) {
		this.speedBonus = speedBonus;
		return this;
	}

	public SlingshotBuilder damageBonus(float damageBonus) {
		this.damageBonus = damageBonus;
		return this;
	}
}