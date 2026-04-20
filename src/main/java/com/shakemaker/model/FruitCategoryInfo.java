package com.shakemaker.model;

import java.util.Objects;

public class FruitCategoryInfo {
    private final FruitCategory key;
    private final String label;
    private final String emoji;

    public FruitCategoryInfo(FruitCategory key, String label, String emoji) {
        this.key = Objects.requireNonNull(key, "key");
        this.label = Objects.requireNonNull(label, "label");
        this.emoji = Objects.requireNonNull(emoji, "emoji");
    }

    public FruitCategory getKey() {
        return key;
    }

    public String getLabel() {
        return label;
    }

    public String getEmoji() {
        return emoji;
    }
}
