package exceptions;

/** Thrown when someone tries to order a menu item that is marked unavailable. */
public class ItemUnavailableException extends Exception {

    /**
     * Creates the exception for the given item name.
     * @param itemName the name of the unavailable item
     */
    public ItemUnavailableException(final String itemName) {
        super("Sorry, \"" + itemName + "\" is not available right now.");
    }
}
