package com.shakemaker.model;

public enum FruitCategory {
    TROPICAL("Tropical & PH Native", "\uD83C\uDF34"),
    BERRY("Berries", "\uD83C\uDF53"),
    CITRUS("Citrus", "\uD83C\uDF4A"),
    OTHER("Other Fruits", "\uD83C\uDF4E"),
    VEGGIE("Veggies", "\uD83E\uDD55");

    private final String label;
    private final String emoji;

    FruitCategory(String label, String emoji) {
        this.label = label;
        this.emoji = emoji;
    }

    public String getLabel() {
        return label;
    }

    public String getEmoji() {
        return emoji;
    }
}
