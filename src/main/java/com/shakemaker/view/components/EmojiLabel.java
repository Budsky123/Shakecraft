package com.shakemaker.view.components;

import javafx.scene.control.Label;
import javafx.scene.text.Font;

public class EmojiLabel extends Label {
    public EmojiLabel(String emoji, double size) {
        super(emoji);
        setFont(Font.font(detectEmojiFont(), size));
    }

    private static String detectEmojiFont() {
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) {
            return "Segoe UI Emoji";
        }
        if (os.contains("mac")) {
            return "Apple Color Emoji";
        }
        return "Noto Color Emoji";
    }
}
