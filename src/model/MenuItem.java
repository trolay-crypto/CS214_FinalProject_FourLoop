package model;

/** Abstract parent of everything that can be sold in the canteen. */
public abstract class MenuItem {

    private final String id;
    private String name;
    private double basePrice;
    private boolean available = true;

    /**
     * Creates a menu item. All values are validated.
     * @param id unique ID (cannot change later)
     * @param name display name (no commas)
     * @param basePrice price greater than 0
     */
    public MenuItem(String id, String name, double basePrice) {
        this.id = cleanText(id, "ID");
        setName(name);
        setBasePrice(basePrice);
    }

    /**
     * Trims text and rejects empty values or special characters that would break the CSV file.
     * @param text the text to check
     * @param label the field name used in the error message
     * @return the trimmed text
     */
    protected static String cleanText(String text, String label) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " cannot be empty.");
        }
        if (text.contains(",") || text.contains(";") || text.contains(":")) {
            throw new IllegalArgumentException(label + " cannot contain , ; or : characters.");
        }
        return text.trim();
    }

    /** @return the unique ID */
    public String getId() { return id; }

    /** @return the item name */
    public String getName() { return name; }

    /**
     * Changes the name after validating it.
     * @param name the new name
     */
    public void setName(String name) { this.name = cleanText(name, "Name"); }

    /** @return the base price */
    public double getBasePrice() { return basePrice; }

    /**
     * Changes the base price after validating it.
     * @param basePrice a price greater than 0 and at most 10,000
     */
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0 || basePrice > 10000) {
            throw new IllegalArgumentException("Price must be greater than 0 and at most 10,000.");
        }
        this.basePrice = basePrice;
    }

    /** @return true if the item can be ordered */
    public boolean isAvailable() { return available; }

    /** @param available true if the item can be ordered */
    public void setAvailable(boolean available) { this.available = available; }

    /** @return the final price of one unit, which depends on the kind of item */
    public abstract double computePrice();

    /** @return the type name saved in the file, such as Meal */
    public abstract String getType();

    /** @return the type-specific detail as text (for example the drink size) */
    public abstract String getExtra();

    /**
     * Sets the type-specific detail from text, with validation.
     * @param text the new detail value
     */
    public abstract void setExtra(String text);

    /** @return a short hint telling the user what the extra detail means */
    public abstract String getExtraHint();

    /** @return one CSV line: type,id,name,basePrice,available,extra */
    public String toCsv() {
        return getType() + "," + id + "," + name + "," + basePrice + "," + available + "," + getExtra();
    }

    @Override
    public String toString() {
        return id + " - " + name + " (" + getType() + ")";
    }
}
