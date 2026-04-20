package com.shakemaker.model;

public enum AddonCategory {
    SWEETENER("Sweeteners", "\uD83C\uDF6C"),
    ICE("Ice", "\uD83E\uDDCA"),
    TOPPING("Toppings", "\uD83C\uDF6B"),
    BOOSTER("Boosters", "\uD83D\uDCAA");

    private final String label;
    private final String emoji;

    AddonCategory(String label, String emoji) {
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
