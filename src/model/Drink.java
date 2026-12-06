package model;

/** A drink sold in size S, M, or L. Bigger sizes cost more. */
public class Drink extends MenuItem implements Discountable {

    private String size = "M";

    /**
     * Creates a medium-size drink.
     * @param id unique ID
     * @param name drink name
     * @param basePrice base price (small size)
     */
    public Drink(String id, String name, double basePrice) {
        super(id, name, basePrice);
    }

    /** @return the size letter S, M, or L */
    public String getSize() { return size; }

    /**
     * Changes the size after validating it.
     * @param size S, M, or L
     */
    public void setSize(String size) {
        String s = size == null ? "" : size.trim().toUpperCase();
        if (!s.equals("S") && !s.equals("M") && !s.equals("L")) {
            throw new IllegalArgumentException("Size must be S, M, or L.");
        }
        this.size = s;
    }

    @Override
    public double computePrice() {
        switch (size) {
            case "M": return getBasePrice() + 10;
            case "L": return getBasePrice() + 20;
            default: return getBasePrice();
        }
    }

    @Override
    public String getType() { return "Drink"; }

    @Override
    public String getExtra() { return size; }

    @Override
    public void setExtra(String text) { setSize(text); }

    @Override
    public String getExtraHint() { return "Size (S/M/L)"; }

    @Override
    public boolean isDiscountEligible() { return true; }

    @Override
    public double applyDiscount(double percent) { return computePrice() * (1 - percent / 100.0); }
}
