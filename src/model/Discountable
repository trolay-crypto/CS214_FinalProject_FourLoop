package model;

/** Ability shared by different kinds of things that can receive a discount. */
public interface Discountable {

    /**
     * Tells whether this object can receive a discount.
     * @return true if a discount may be applied
     */
    boolean isDiscountEligible();

    /**
     * Computes the price after a percentage discount.
     * @param percent discount from 0 to 100
     * @return the discounted amount
     */
    double applyDiscount(double percent);
}
