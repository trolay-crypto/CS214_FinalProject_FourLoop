package model;

/** A meal. Adding rice costs extra. */
public class Meal extends MenuItem implements Discountable {

    private static final double RICE_PRICE = 15.0;
    private boolean withRice;

    /**
     * Creates a meal without rice.
     * @param id unique ID
     * @param name meal name
     * @param basePrice base price
     */
    public Meal(String id, String name, double basePrice) {
        this(id, name, basePrice, false);
    }

    /**
     * Creates a meal and chooses whether rice is included.
     * @param id unique ID
     * @param name meal name
     * @param basePrice base price
     * @param withRice true if rice is added
     */
    public Meal(String id, String name, double basePrice, boolean withRice) {
        super(id, name, basePrice);
        this.withRice = withRice;
    }

    /** @return true if rice is included */
    public boolean isWithRice() { return withRice; }

    /** @param withRice true if rice is included */
    public void setWithRice(boolean withRice) { this.withRice = withRice; }

    @Override
    public double computePrice() { return getBasePrice() + (withRice ? RICE_PRICE : 0); }

    @Override
    public String getType() { return "Meal"; }

    @Override
    public String getExtra() { return withRice ? "yes" : "no"; }

    @Override
    public void setExtra(String text) {
        String t = text == null ? "" : text.trim().toLowerCase();
        if (t.equals("yes") || t.equals("true")) {
            withRice = true;
        } else if (t.equals("no") || t.equals("false")) {
            withRice = false;
        } else {
            throw new IllegalArgumentException("With rice? Please type yes or no.");
        }
    }

    @Override
    public String getExtraHint() { return "With rice? (yes/no)"; }

    @Override
    public boolean isDiscountEligible() { return true; }

    @Override
    public double applyDiscount(double percent) { return computePrice() * (1 - percent / 100.0); }
}
