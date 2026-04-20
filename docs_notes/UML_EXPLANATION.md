# UML Class Diagram - Explained

## Class Descriptions

### Ingredient (Abstract Base Class)
**Purpose:** Common parent for all selectable ingredients (fruits, milks, addons).

**Fields:**
- `id` (String) — Unique identifier
- `name` (String) — Display name
- `emoji` (String) — Unicode emoji representation

**Methods:**
- `getId()` — Returns the ID
- `getName()` — Returns the name
- `getEmoji()` — Returns the emoji

**Why Abstract?** All ingredients share the same three fields. Subclasses extend this to add specific properties without duplication.

---

### NutrientProfile (Interface)
**Purpose:** Contract that guarantees any class implementing it provides nutritional information.

**Methods:**
- `getNutrients()` — Returns a NutrientInfo object

**Why an Interface?** Multiple different classes (Fruit, MilkOption, Addon) need to provide nutrition data but calculate it differently. The interface ensures consistency without forcing inheritance.

---

### Fruit (Class)
**Purpose:** Represents a fruit ingredient with color, weight, and nutrition.

**Fields:**
- `color` (Color) — JavaFX Color for visual rendering
- `avgWeightG` (int) — Average serving size in grams
- `description` (String) — Short description
- `category` (FruitCategory) — Enum (TROPICAL, BERRY, CITRUS, etc.)
- `nutrients` (NutrientInfo) — Nutritional data per serving

**Methods:**
- `getColorHex()` — Converts color to hex string for CSS

**Extends:** Ingredient (inherits id, name, emoji)  
**Implements:** NutrientProfile

---

### MilkOption (Class)
**Purpose:** Represents milk types with per-100ml nutrition.

**Fields:**
- `caloriesPer100ml` (double) — Calories per 100ml
- `fatPer100ml` (double) — Fat content per 100ml
- `proteinPer100ml` (double) — Protein per 100ml
- `carbsPer100ml` (double) — Carbs per 100ml
- `sugarPer100ml` (double) — Sugar per 100ml

**Methods:**
- `getNutrients()` — Builds and returns NutrientInfo

**Extends:** Ingredient  
**Implements:** NutrientProfile

---

### Addon (Class)
**Purpose:** Represents optional additions (sweeteners, ice, toppings, boosters).

**Fields:**
- `category` (AddonCategory) — Enum (SWEETENER, ICE, TOPPING, BOOSTER)
- `unit` (String) — Unit of measurement (tsp, tbsp, cups, pcs, scoop)
- `defaultAmount` (double) — Default starting amount
- `maxAmount` (double) — Maximum allowed amount
- `step` (double) — Increment step for adjustments
- `caloriesPerUnit` (double) — Calories per unit
- `sugarPerUnit` (double) — Sugar per unit
- `proteinPerUnit` (double) — Protein per unit

**Methods:**
- `getNutrients()` — Builds and returns NutrientInfo

**Extends:** Ingredient  
**Implements:** NutrientProfile

---

### NutrientInfo (Class)
**Purpose:** Data holder for all 8 tracked nutrients.

**Fields:**
- `calories`, `protein`, `carbs`, `fiber`, `sugar`, `vitaminC`, `potassium`, `fat` (all double)

**Methods:**
- `scale(factor)` — Multiplies all nutrients by a factor (used for scaling portions)
- `add(other)` — Adds two NutrientInfo objects together (used for cumulative totals)
- Getters for each nutrient

**Immutable:** All fields are final, so it can't be modified once created.

---

### ShakeRecipe (Class)
**Purpose:** Holds the complete state of an in-progress shake.

**Fields:**
- `fruits` (ObservableList<FruitSelection>) — Selected fruits with quantities
- `milk` (ObjectProperty<MilkOption>) — Selected milk type (observable)
- `milkAmountMl` (IntegerProperty) — Milk amount in ml (observable)
- `addons` (ObservableList<AddonSelection>) — Selected addons with amounts

**Methods:**
- `reset()` — Clears all selections and returns to defaults
- Property accessors (for UI binding)

**Observable Properties:** Uses JavaFX properties so the UI automatically updates when values change.

---

### FruitSelection & AddonSelection (Classes)
**Purpose:** Pairs an ingredient with its selected quantity/amount.

**FruitSelection:**
- `fruit` (Fruit) — Reference to the fruit
- `quantity` (IntegerProperty) — How many of this fruit (1-5)

**AddonSelection:**
- `addon` (Addon) — Reference to the addon
- `amount` (DoubleProperty) — How much of this addon

**Why separate?** Keeps ingredients stateless (reusable) and quantities mutable in the recipe.

---

### NutritionCalculator (Utility Class)
**Purpose:** Static utility that computes total nutrition for a complete shake.

**Methods:**
- `calculate(recipe)` — Takes a ShakeRecipe, sums nutrition from all fruits, milk, and addons, returns total NutrientInfo

**Logic:**
1. Start with zero nutrients
2. For each selected fruit: multiply its nutrients by its quantity
3. For the milk: multiply its per-100ml nutrients by (amount / 100)
4. For each addon: multiply its per-unit nutrients by its amount
5. Sum all together

**Why a utility?** No state needed, just pure calculation.

---

## Relationships Explained

### Inheritance (`extends`): Solid line with hollow triangle →

**`Fruit` extends `Ingredient`**
- Fruit IS-A Ingredient
- Inherits: id, name, emoji
- Adds: color, avgWeightG, description, category, nutrients

**`MilkOption` extends `Ingredient`**
- MilkOption IS-A Ingredient
- Inherits: id, name, emoji
- Adds: per-100ml nutrition fields

**`Addon` extends `Ingredient`**
- Addon IS-A Ingredient
- Inherits: id, name, emoji
- Adds: category, unit, amounts, nutrition per unit

### Implementation (`implements`): Dashed line with hollow triangle ⇢

**`Fruit` implements `NutrientProfile`**
- Fruit promises to provide `getNutrients()`
- Returns its stored NutrientInfo

**`MilkOption` implements `NutrientProfile`**
- MilkOption promises to provide `getNutrients()`
- Constructs and returns NutrientInfo from per-100ml fields

**`Addon` implements `NutrientProfile`**
- Addon promises to provide `getNutrients()`
- Constructs and returns NutrientInfo from per-unit fields

### Composition/Association: Plain line with arrow →

**`ShakeRecipe` contains `FruitSelection` list**
- ShakeRecipe HAS-A collection of FruitSelection
- Represents: "which fruits are in this shake?"

**`ShakeRecipe` contains `AddonSelection` list**
- ShakeRecipe HAS-A collection of AddonSelection
- Represents: "which addons are in this shake?"

**`ShakeRecipe` contains `MilkOption`**
- ShakeRecipe HAS-A MilkOption
- Represents: "which milk is in this shake?"

**`NutritionCalculator` uses `ShakeRecipe`**
- NutritionCalculator takes a ShakeRecipe as input
- Does not own it, just reads it to calculate totals

---

## Design Patterns Used

### Strategy Pattern (Polymorphism)
Different ingredients (Fruit, MilkOption, Addon) implement `NutrientProfile` differently, so `NutritionCalculator` can treat them uniformly.

### Template Method (Inheritance)
`Ingredient` defines common fields; subclasses add their own specifics.

### Data Transfer Object (DTO)
`NutrientInfo`, `FruitSelection`, `AddonSelection` are simple data holders with getters/setters.

### Utility/Helper
`NutritionCalculator` is a stateless utility class with static methods.
