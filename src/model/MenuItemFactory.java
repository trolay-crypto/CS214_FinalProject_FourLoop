package model;

/** Builds the right kind of MenuItem from plain text values. Used by the GUI and the file loader. */
public class MenuItemFactory {

    private MenuItemFactory() { }

    /**
     * Creates a menu item of the given type.
     * @param type Meal, Drink, or Snack
     * @param id unique ID
     * @param name item name
     * @param price price text such as "85.50"
     * @param extra the type-specific detail (yes/no, S/M/L, or pieces)
     * @return the new item
     * @throws IllegalArgumentException if any value is invalid
     */
    public static MenuItem create(String type, String id, String name, String price, String extra) {
        double p;
        try {
            p = Double.parseDouble(price == null ? "" : price.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Price must be a number, for example 85.50.");
        }
        MenuItem item;
        switch (type == null ? "" : type.trim()) {
            case "Meal": item = new Meal(id, name, p); break;
            case "Drink": item = new Drink(id, name, p); break;
            case "Snack": item = new Snack(id, name, p); break;
            default: throw new IllegalArgumentException("Unknown item type: " + type);
        }
        item.setExtra(extra);
        return item;
    }

    /**
     * Gives the hint text for the type-specific detail of a type.
     * @param type Meal, Drink, or Snack
     * @return a short hint, or an empty string for an unknown type
     */
    public static String hintFor(String type) {
        switch (type == null ? "" : type) {
            case "Meal": return "With rice? (yes/no)";
            case "Drink": return "Size (S/M/L)";
            case "Snack": return "Pieces per serving (1-20)";
            default: return "";
        }
    }
}
