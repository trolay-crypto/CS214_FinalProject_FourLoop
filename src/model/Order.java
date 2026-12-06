package model;

import exceptions.ItemUnavailableException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** A customer order. It holds a list of menu items and computes the total. */
public class Order implements Discountable {

    /** The stages an order goes through. */
    public enum Status { PENDING, SERVED, CANCELLED }

    private final String orderId;
    private String customerName;
    private Status status = Status.PENDING;
    private double discountPercent = 0;
    private final List<MenuItem> items = new ArrayList<>();

    /**
     * Creates an empty pending order.
     * @param orderId unique order ID such as O-001
     * @param customerName the customer's name (fake names only)
     */
    public Order(String orderId, String customerName) {
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be empty.");
        }
        this.orderId = orderId.trim();
        setCustomerName(customerName);
    }

    /** @return the order ID */
    public String getOrderId() { return orderId; }

    /** @return the customer's name */
    public String getCustomerName() { return customerName; }

    /**
     * Changes the customer name after validating it.
     * @param customerName a non-empty name without commas
     */
    public void setCustomerName(String customerName) {
        this.customerName = MenuItem.cleanText(customerName, "Customer name");
    }

    /** @return the current status */
    public Status getStatus() { return status; }

    /** @param status the new status */
    public void setStatus(Status status) { this.status = status; }

    /** @return the discount percent applied to this order */
    public double getDiscountPercent() { return discountPercent; }

    /**
     * Sets the discount percent after validating it.
     * @param percent a number from 0 to 50
     */
    public void setDiscountPercent(double percent) {
        if (percent < 0 || percent > 50) {
            throw new IllegalArgumentException("Discount must be from 0 to 50 percent.");
        }
        this.discountPercent = percent;
    }

    /**
     * Adds one unit of an item.
     * @param item the item to add
     * @throws ItemUnavailableException if the item is not available
     */
    public void addItem(MenuItem item) throws ItemUnavailableException {
        addItem(item, 1);
    }

    /**
     * Adds several units of an item (overloaded version).
     * @param item the item to add
     * @param quantity how many units, from 1 to 50
     * @throws ItemUnavailableException if the item is not available
     */
    public void addItem(MenuItem item, int quantity) throws ItemUnavailableException {
        if (item == null) {
            throw new IllegalArgumentException("Please choose an item first.");
        }
        if (quantity < 1 || quantity > 50) {
            throw new IllegalArgumentException("Quantity must be from 1 to 50.");
        }
        if (!item.isAvailable()) {
            throw new ItemUnavailableException(item.getName());
        }
        for (int i = 0; i < quantity; i++) {
            items.add(item);
        }
    }

    /**
     * Adds items when loading a saved order. It skips the availability check,
     * because the order was already placed in the past.
     * @param item the item to add
     * @param quantity how many units
     */
    public void restoreItem(MenuItem item, int quantity) {
        for (int i = 0; i < quantity; i++) {
            items.add(item);
        }
    }

    /**
     * Checks whether the order contains a menu item.
     * @param itemId the menu item ID
     * @return true if at least one unit of that item is in the order
     */
    public boolean containsItem(String itemId) {
        for (MenuItem item : items) {
            if (item.getId().equals(itemId)) return true;
        }
        return false;
    }

    /** @return true if no items were added yet */
    public boolean isEmpty() { return items.isEmpty(); }

    /** @return number of item units in the order */
    public int getItemCount() { return items.size(); }

    /**
     * Adds up the price of every item. Java picks the correct computePrice() for each
     * kind of item at run time. This is polymorphism.
     * @return the total before the order discount
     */
    public double getSubtotal() {
        double sum = 0;
        for (MenuItem item : items) {
            sum += item.computePrice();
        }
        return sum;
    }

    /** @return the final total after the order discount */
    public double getTotal() { return applyDiscount(discountPercent); }

    @Override
    public boolean isDiscountEligible() { return status != Status.CANCELLED && !items.isEmpty(); }

    @Override
    public double applyDiscount(double percent) { return getSubtotal() * (1 - percent / 100.0); }

    /** @return one text line per different item, such as "2 x Adobo = 170.00" */
    public List<String> getLineSummaries() {
        Map<MenuItem, Integer> counts = new LinkedHashMap<>();
        for (MenuItem item : items) {
            counts.merge(item, 1, Integer::sum);
        }
        List<String> lines = new ArrayList<>();
        for (Map.Entry<MenuItem, Integer> e : counts.entrySet()) {
            double lineTotal = e.getKey().computePrice() * e.getValue();
            lines.add(String.format("%d x %s = %.2f", e.getValue(), e.getKey().getName(), lineTotal));
        }
        return lines;
    }

    /** @return one CSV line: orderId,customer,status,discount,itemId:qty;itemId:qty */
    public String toCsv() {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (MenuItem item : items) {
            counts.merge(item.getId(), 1, Integer::sum);
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            if (sb.length() > 0) sb.append(';');
            sb.append(e.getKey()).append(':').append(e.getValue());
        }
        return orderId + "," + customerName + "," + status + "," + discountPercent + "," + sb;
    }
}
