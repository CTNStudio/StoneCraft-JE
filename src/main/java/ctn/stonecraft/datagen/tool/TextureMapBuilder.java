package ctn.stonecraft.datagen.tool;

import java.util.LinkedHashMap;
import java.util.Map;

public class TextureMapBuilder {
	private static final String             EMPTY_STRING    = "";
	private static final float              ROUNDING_FACTOR = 100.0f;
	private final        Map<Float, String> textureMap;
	private final        int                maxCount;
	private final        float              correct;

	public TextureMapBuilder() {
		this(64);
	}

	public TextureMapBuilder(int maxCount) {
		if (maxCount <= 0) {
			throw new IllegalArgumentException("maxCount must be greater than 0");
		}

		this.textureMap = new LinkedHashMap<>();
		float correctValue = 1.0f;
		for (int i = 0, j = String.valueOf(maxCount).length(); i < j; i++) {
			correctValue *= 0.1f;
		}
		this.correct = correctValue;

		for (int i = 0; i < maxCount; i++) {
			textureMap.put(round(i * correctValue), EMPTY_STRING);
		}
		this.maxCount = maxCount;
	}

	public static float round(float value) {
		return Math.round(value * ROUNDING_FACTOR) / ROUNDING_FACTOR;
	}

	public TextureMapBuilder sharing(String[] names) {
		validateNamesArray(names);

		int count = (int) round((float) maxCount / names.length);
		if (count == 0) {
			count = 1;
		}

		for (int i = 0, j = 0, k = 0; i < maxCount; i++, k++) {
			String name = names[j];
			if (k == count && i > 0) {
				j = Math.min(j + 1, names.length - 1);
				k = 0;
			}
			textureMap.put(round(i * correct), name);
		}
		return this;
	}

	private void validateNamesArray(String[] names) {
		if (names == null || names.length == 0) {
			throw new IllegalArgumentException("names array cannot be null or empty");
		}
	}

	public TextureMapBuilder sharing(int sharingCount) {
		return sharingInternal("", sharingCount);
	}

	private TextureMapBuilder sharingInternal(String prefix, int sharingCount) {
		validateSharingCount(sharingCount);

		int count = Math.max(1, Math.round((float) maxCount / sharingCount));

		for (int i = 0, j = 0, k = 0; i < maxCount; i++, k++) {
			if (k == count && i > 0) {
				j = Math.min(j + 1, sharingCount - 1);
				k = 0;
			}
			String name = j != 0 ? prefix + j : "";
			textureMap.put(round(i * correct), name);
		}
		return this;
	}

	private void validateSharingCount(int sharingCount) {
		if (sharingCount <= 0) {
			throw new IllegalArgumentException("sharingCount must be greater than 0");
		}
	}

	public TextureMapBuilder sharing(String additional, int sharingCount) {
		if (additional == null) {
			additional = "";
		}
		return sharingInternal(additional, sharingCount);
	}

	public TextureMapBuilder sharingWithoutHeadAndTail(String[] names) {
		validateNamesArray(names);

		if (maxCount <= 2) {
			return this;
		}

		return sharing(1, maxCount - 2, names);
	}

	public TextureMapBuilder sharing(int startIndex, int endIndex, String[] names) {
		validateNamesArray(names);
		validateIndexRange(startIndex, endIndex);

		int range = endIndex - startIndex + 1;
		int count = Math.max(1, Math.round((float) range / names.length));

		for (int i = startIndex, j = 1, k = 0; i <= endIndex; i++, k++) {
			String name = names[j];
			if (k == count) {
				j++;
				k = 0;
			}
			textureMap.put(round(i * correct), name);
		}
		return this;
	}

	private void validateIndexRange(int startIndex, int endIndex) {
		if (startIndex < 0 || endIndex >= maxCount || startIndex > endIndex) {
			throw new IllegalArgumentException("startIndex and endIndex must be valid range");
		}
	}

	public TextureMapBuilder sharingWithoutHeadAndTail(int sharingCount) {
		return sharingWithoutHeadAndTail("", sharingCount);
	}

	public TextureMapBuilder sharingWithoutHeadAndTail(String additional, int sharingCount) {
		if (additional == null) {
			additional = "";
		}

		if (maxCount <= 2) {
			return this;
		}

		return sharing(1, maxCount - 2, additional, sharingCount);
	}

	public TextureMapBuilder sharing(int startIndex, int endIndex, String additional, int sharingCount) {
		if (additional == null) {
			additional = "";
		}
		return sharingInternal(startIndex, endIndex, additional, sharingCount);
	}

	private TextureMapBuilder sharingInternal(int startIndex, int endIndex, String prefix, int groupCount) {
		validateSharingCount(groupCount);
		validateIndexRange(startIndex, endIndex);

		int range = endIndex - startIndex + 1;
		int count = Math.max(1, Math.round((float) range / groupCount));
		for (int i = startIndex, j = 1, k = 0; i <= endIndex; i++, k++) {
			if (k == count) {
				j++;
				k = 0;
			}
			String name = prefix + j;
			textureMap.put(round(i * correct), name);
		}
		return this;
	}

	public TextureMapBuilder sharing(int startIndex, int endIndex, int sharingCount) {
		return sharingInternal(startIndex, endIndex, "", sharingCount);
	}

	public TextureMapBuilder head(String name) {
		textureMap.put(0.0f, name);
		return this;
	}

	public TextureMapBuilder tail(String name) {
		textureMap.put(round((maxCount - 1) * correct), name);
		return this;
	}

	public TextureMapBuilder set(float index1, float index2, String name) {
		if (index1 > index2) {
			float temp = index1;
			index1 = index2;
			index2 = temp;
		}

		int start = Math.round(index1 / correct);
		int end = Math.round(index2 / correct);
		for (int i = start; i < end; i++) {
			textureMap.put(round(i * correct), name);
		}
		return this;
	}

	public TextureMapBuilder set(int index, String name) {
		if (index < 0) {
			throw new IllegalArgumentException("index must be greater than or equal to 0");
		}
		return set(round(index * correct), name);
	}

	public TextureMapBuilder set(float index, String name) {
		textureMap.put(index, name);
		return this;
	}

	public Map<Float, String> builder() {
		return textureMap;
	}
}