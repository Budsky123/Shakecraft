package com.shakemaker.model;

import java.util.Objects;

public abstract class Ingredient {
    private final String id;
    private final String name;
    private final String emoji;

    protected Ingredient(String id, String name, String emoji) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        this.emoji = Objects.requireNonNull(emoji, "emoji");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmoji() {
        return emoji;
    }
}
