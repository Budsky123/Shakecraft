package com.shakemaker.data;

import com.shakemaker.model.Fruit;
import com.shakemaker.model.FruitCategory;
import com.shakemaker.model.NutrientInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javafx.scene.paint.Color;

public final class FruitData {
    private static final List<Fruit> FRUITS = List.of(
        new Fruit("mango", "Carabao Mango", "\uD83E\uDD6D", Color.web("#FFB347"), 200,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(134, 1.8, 35, 3.6, 30.6, 72.6, 334, 0.8)),
        new Fruit("banana", "Lakatan Banana", "\uD83C\uDF4C", Color.web("#FFE135"), 120,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(107, 1.3, 27, 3.1, 14.4, 10.3, 422, 0.4)),
        new Fruit("papaya", "Papaya", "\uD83C\uDF48", Color.web("#FF8C42"), 300,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(129, 1.9, 33, 5.1, 23.4, 183, 780, 0.8)),
        new Fruit("coconut", "Buko (Young Coconut)", "\uD83E\uDD65", Color.web("#F5F5DC"), 150,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(159, 1.5, 6.8, 4.5, 2.5, 4.5, 356, 15)),
        new Fruit("guava", "Bayabas (Guava)", "\uD83C\uDF50", Color.web("#90EE90"), 170,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(115, 4.3, 24.3, 9.1, 14.8, 387, 688, 1.6)),
        new Fruit("jackfruit", "Langka (Jackfruit)", "\uD83C\uDF48", Color.web("#E8C840"), 160,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(155, 2.4, 39.6, 2.6, 31.5, 22.7, 739, 1)),
        new Fruit("durian", "Durian", "\uD83C\uDF50", Color.web("#C4A35A"), 240,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(357, 3.6, 65.8, 9.2, 0, 47.9, 1060, 13)),
        new Fruit("atis", "Atis (Sugar Apple)", "\uD83C\uDF4F", Color.web("#A8D8B9"), 180,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(170, 3.2, 42, 6.8, 35, 60, 500, 0.5)),
        new Fruit("rambutan", "Rambutan", "\uD83C\uDF52", Color.web("#DC143C"), 30,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(25, 0.2, 6.3, 0.3, 5.8, 1.5, 63, 0.1)),
        new Fruit("mangosteen", "Mangosteen", "\uD83E\uDED0", Color.web("#8B008B"), 80,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(58, 0.3, 14.3, 1.4, 12.8, 2.2, 38, 0.4)),
        new Fruit("lanzones", "Lanzones", "\uD83C\uDF51", Color.web("#DAA520"), 15,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(10, 0.1, 2.5, 0.2, 2, 1.2, 32, 0)),
        new Fruit("pineapple", "Pineapple", "\uD83C\uDF4D", Color.web("#FFD700"), 165,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(83, 0.9, 21.6, 2.3, 16.3, 79.3, 180, 0.2)),
        new Fruit("dragonfruit", "Dragon Fruit", "\uD83E\uDE77", Color.web("#FF1493"), 200,
            "", FruitCategory.TROPICAL,
            new NutrientInfo(102, 2.2, 22, 5.6, 16, 8.4, 544, 0.8)),

        new Fruit("calamansi", "Calamansi", "\uD83C\uDF4B", Color.web("#7BC74D"), 15,
            "", FruitCategory.CITRUS,
            new NutrientInfo(4.5, 0.1, 1.2, 0.3, 0.6, 7.5, 15, 0)),
        new Fruit("orange", "Orange", "\uD83C\uDF4A", Color.web("#FF8C00"), 180,
            "", FruitCategory.CITRUS,
            new NutrientInfo(85, 1.7, 21.2, 4.3, 16.8, 95.8, 326, 0.2)),
        new Fruit("pomelo", "Pomelo", "\uD83C\uDF48", Color.web("#ADFF2F"), 300,
            "", FruitCategory.CITRUS,
            new NutrientInfo(114, 2.3, 28.7, 1.8, 24, 184.8, 640, 0.1)),

        new Fruit("strawberry", "Strawberry", "\uD83C\uDF53", Color.web("#FF4757"), 150,
            "", FruitCategory.BERRY,
            new NutrientInfo(49, 1, 11.7, 3, 7.4, 88.2, 231, 0.5)),
        new Fruit("blueberry", "Blueberry", "\uD83E\uDED0", Color.web("#4169E1"), 150,
            "", FruitCategory.BERRY,
            new NutrientInfo(86, 1.1, 21.4, 3.6, 14.9, 14.6, 114, 0.5)),
        new Fruit("raspberry", "Raspberry", "\uD83D\uDD34", Color.web("#E74C6F"), 125,
            "", FruitCategory.BERRY,
            new NutrientInfo(65, 1.5, 14.7, 8, 5.4, 32.5, 186, 0.8)),
        new Fruit("grapes", "Grapes", "\uD83C\uDF47", Color.web("#6B5B95"), 150,
            "", FruitCategory.BERRY,
            new NutrientInfo(104, 1.1, 27.3, 1.4, 23.4, 5.4, 288, 0.2)),

        new Fruit("watermelon", "Watermelon", "\uD83C\uDF49", Color.web("#FF6B6B"), 280,
            "", FruitCategory.OTHER,
            new NutrientInfo(84, 1.7, 21.1, 1.1, 17.5, 22.7, 314, 0.4)),
        new Fruit("apple", "Apple", "\uD83C\uDF4E", Color.web("#FF3B30"), 182,
            "", FruitCategory.OTHER,
            new NutrientInfo(95, 0.5, 25.1, 4.4, 18.9, 8.4, 195, 0.3)),
        new Fruit("kiwi", "Kiwi", "\uD83E\uDD5D", Color.web("#8BC34A"), 75,
            "", FruitCategory.OTHER,
            new NutrientInfo(46, 0.9, 11, 2.3, 6.8, 70.5, 237, 0.4)),
        new Fruit("avocado", "Avocado", "\uD83E\uDD51", Color.web("#568203"), 150,
            "", FruitCategory.OTHER,
            new NutrientInfo(240, 3, 12.8, 10.1, 1, 15, 727, 22)),

        new Fruit("corn", "Sweet Corn", "\uD83C\uDF3D", Color.web("#FFD93D"), 150,
            "", FruitCategory.VEGGIE,
            new NutrientInfo(132, 4.9, 29, 3.1, 9.6, 10.2, 406, 1.8)),
        new Fruit("carrots", "Carrots", "\uD83E\uDD55", Color.web("#FF7F32"), 120,
            "", FruitCategory.VEGGIE,
            new NutrientInfo(49, 1.1, 11.5, 3.4, 5.6, 7.1, 384, 0.3))
    );

    static {
        validate();
    }

    private FruitData() {
    }

    public static List<Fruit> getAll() {
        return FRUITS;
    }

    public static Fruit getById(String id) {
        for (Fruit fruit : FRUITS) {
            if (fruit.getId().equals(id)) {
                return fruit;
            }
        }
        return null;
    }

    public static List<Fruit> getByCategory(FruitCategory category) {
        List<Fruit> results = new ArrayList<>();
        for (Fruit fruit : FRUITS) {
            if (fruit.getCategory() == category) {
                results.add(fruit);
            }
        }
        return List.copyOf(results);
    }

    private static void validate() {
        if (FRUITS.isEmpty()) {
            throw new IllegalStateException("Fruit list is empty");
        }

        Set<String> ids = new HashSet<>();
        for (Fruit fruit : FRUITS) {
            if (fruit.getId().isBlank()) {
                throw new IllegalStateException("Fruit id is blank");
            }
            if (!ids.add(fruit.getId())) {
                throw new IllegalStateException("Duplicate fruit id: " + fruit.getId());
            }
            if (fruit.getAvgWeightG() <= 0) {
                throw new IllegalStateException("Invalid avg weight for " + fruit.getId());
            }
            NutrientInfo n = fruit.getNutrients();
            if (n.getCalories() < 0 || n.getProtein() < 0 || n.getCarbs() < 0
                || n.getFiber() < 0 || n.getSugar() < 0 || n.getVitaminC() < 0
                || n.getPotassium() < 0 || n.getFat() < 0) {
                throw new IllegalStateException("Negative nutrient for " + fruit.getId());
            }
        }
    }
}
