package com.shakemaker.data;

import com.shakemaker.model.MilkOption;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class MilkData {
    private static final List<MilkOption> MILKS = List.of(
        new MilkOption("whole", "Whole Milk", "\uD83E\uDD5B",
            61, 3.3, 3.2, 4.8, 5.0),
        new MilkOption("skim", "Skim Milk", "\uD83E\uDD5B",
            34, 0.1, 3.4, 5.0, 5.0),
        new MilkOption("coconut_milk", "Coconut Milk", "\uD83E\uDD65",
            230, 24, 2.3, 6.0, 3.3),
        new MilkOption("almond", "Almond Milk", "\uD83C\uDF30",
            15, 1.1, 0.6, 0.3, 0.0),
        new MilkOption("oat", "Oat Milk", "\uD83C\uDF3E",
            48, 1.5, 1.0, 9.3, 4.0),
        new MilkOption("soy", "Soy Milk", "\uD83E\uDED8",
            33, 1.8, 2.8, 1.2, 1.0)
    );

    static {
        validate();
    }

    private MilkData() {
    }

    public static List<MilkOption> getAll() {
        return MILKS;
    }

    public static MilkOption getDefault() {
        return MILKS.get(0);
    }

    public static MilkOption getById(String id) {
        for (MilkOption milk : MILKS) {
            if (milk.getId().equals(id)) {
                return milk;
            }
        }
        return null;
    }

    private static void validate() {
        if (MILKS.isEmpty()) {
            throw new IllegalStateException("Milk list is empty");
        }

        Set<String> ids = new HashSet<>();
        for (MilkOption milk : MILKS) {
            if (milk.getId().isBlank()) {
                throw new IllegalStateException("Milk id is blank");
            }
            if (!ids.add(milk.getId())) {
                throw new IllegalStateException("Duplicate milk id: " + milk.getId());
            }
            if (milk.getCaloriesPer100ml() < 0 || milk.getFatPer100ml() < 0
                || milk.getProteinPer100ml() < 0 || milk.getCarbsPer100ml() < 0
                || milk.getSugarPer100ml() < 0) {
                throw new IllegalStateException("Negative nutrient for " + milk.getId());
            }
        }
    }
}
