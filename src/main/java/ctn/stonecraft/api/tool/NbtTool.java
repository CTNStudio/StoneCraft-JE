package ctn.stonecraft.api.tool;

import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.NotNull;

/** @author wang_ */
public class NbtTool {
	public static @NotNull CompoundTag getOrCreateCompoundTag(CompoundTag nbt, String nbtName) {
		if (!nbt.contains(nbtName)) nbt.put(nbtName, new CompoundTag());
		return nbt.getCompound(nbtName);
	}
}
