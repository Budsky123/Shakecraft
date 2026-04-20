package com.shakemaker.data;

import com.shakemaker.model.Addon;
import com.shakemaker.model.AddonCategory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class AddonData {
    private static final List<Addon> ADDONS = List.of(
        new Addon("white_sugar", "White Sugar", "\uD83C\uDF6C", AddonCategory.SWEETENER,
            "tsp", 2, 8, 1, 16, 4.0, 0.0),
        new Addon("brown_sugar", "Brown Sugar", "\uD83C\uDF6C", AddonCategory.SWEETENER,
            "tsp", 2, 8, 1, 17, 4.5, 0.0),
        new Addon("honey", "Honey", "\uD83C\uDF6F", AddonCategory.SWEETENER,
            "tbsp", 1, 5, 1, 64, 17.0, 0.1),
        new Addon("condensed_milk", "Condensed Milk", "\uD83E\uDD5B", AddonCategory.SWEETENER,
            "tbsp", 1, 4, 1, 61, 10.8, 1.5),
        new Addon("crushed_ice", "Crushed Ice", "\uD83E\uDDCA", AddonCategory.ICE,
            "cups", 1, 3, 0.5, 0, 0, 0),
        new Addon("ice_cubes", "Ice Cubes", "\uD83E\uDDCA", AddonCategory.ICE,
            "pcs", 4, 12, 1, 0, 0, 0),
        new Addon("whipped_cream", "Whipped Cream", "\uD83C\uDF66", AddonCategory.TOPPING,
            "tbsp", 2, 6, 1, 51, 3.6, 0.3),
        new Addon("chocolate_drizzle", "Choco Drizzle", "\uD83C\uDF6B", AddonCategory.TOPPING,
            "tbsp", 1, 3, 1, 73, 8.0, 0.7),
        new Addon("chia_seeds", "Chia Seeds", "\uD83C\uDF31", AddonCategory.BOOSTER,
            "tbsp", 1, 3, 1, 58, 0, 2.0),
        new Addon("protein_powder", "Protein Powder", "\uD83D\uDCAA", AddonCategory.BOOSTER,
            "scoop", 1, 2, 1, 120, 1.0, 24.0),
        new Addon("yogurt", "Greek Yogurt", "\uD83E\uDD63", AddonCategory.BOOSTER,
            "tbsp", 2, 6, 1, 15, 0.6, 1.5)
    );

    static {
        validate();
    }

    private AddonData() {
    }

    public static List<Addon> getAll() {
        return ADDONS;
    }

    public static Addon getById(String id) {
        for (Addon addon : ADDONS) {
            if (addon.getId().equals(id)) {
                return addon;
            }
        }
        return null;
    }

    public static List<Addon> getByCategory(AddonCategory category) {
        List<Addon> results = new ArrayList<>();
        for (Addon addon : ADDONS) {
            if (addon.getCategory() == category) {
                results.add(addon);
            }
        }
        return List.copyOf(results);
    }

    private static void validate() {
        if (ADDONS.isEmpty()) {
            throw new IllegalStateException("Addon list is empty");
        }

        Set<String> ids = new HashSet<>();
        for (Addon addon : ADDONS) {
            if (addon.getId().isBlank()) {
                throw new IllegalStateException("Addon id is blank");
            }
            if (!ids.add(addon.getId())) {
                throw new IllegalStateException("Duplicate addon id: " + addon.getId());
            }
            if (addon.getMaxAmount() < 0 || addon.getStep() <= 0) {
                throw new IllegalStateException("Invalid amounts for " + addon.getId());
            }
            if (addon.getDefaultAmount() < 0 || addon.getDefaultAmount() > addon.getMaxAmount()) {
                throw new IllegalStateException("Default amount out of range for " + addon.getId());
            }
            if (addon.getCaloriesPerUnit() < 0 || addon.getSugarPerUnit() < 0
                || addon.getProteinPerUnit() < 0) {
                throw new IllegalStateException("Negative nutrient for " + addon.getId());
            }
        }
    }
}
