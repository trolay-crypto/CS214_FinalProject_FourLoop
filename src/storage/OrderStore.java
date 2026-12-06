package storage;

import exceptions.DuplicateIdException;
import java.io.IOException;
import java.util.List;
import model.Order;

/** What any order storage must be able to do. */
public interface OrderStore {

    /**
     * Adds an order.
     * @param order the order to add
     * @throws DuplicateIdException if the order ID is already used
     */
    void add(Order order) throws DuplicateIdException;

    /**
     * Finds an order by ID.
     * @param id the order ID
     * @return the order, or null if not found
     */
    Order find(String id);

    /** @return all orders in the order they were placed */
    List<Order> findAll();

    /**
     * Removes an order.
     * @param id the order ID
     */
    void remove(String id);

    /** @return a new unused order ID such as O-004 */
    String nextOrderId();

    /**
     * Loads data from storage.
     * @return messages about damaged lines that were skipped
     * @throws IOException if the file cannot be read
     */
    List<String> load() throws IOException;

    /**
     * Saves all data to storage.
     * @throws IOException if the file cannot be written
     */
    void save() throws IOException;
}
