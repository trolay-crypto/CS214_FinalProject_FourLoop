package exceptions;

/** Thrown when a record is added with an ID that already exists. */
public class DuplicateIdException extends Exception {

    /**
     * Creates the exception for the given duplicate ID.
     * @param id the ID that already exists
     */
    public DuplicateIdException(final String id) {
        super("The ID \"" + id + "\" already exists. Please use a different ID.");
    }
}
