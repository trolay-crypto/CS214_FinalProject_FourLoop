package storage;

import exceptions.DuplicateIdException;
import java.io.IOException;
import java.util.List;
import model.MenuItem;

/** What any menu storage must be able to do. The GUI only talks to this interface. */
public interface MenuStore {

    /**
     * Adds an item.
     * @param item the item to add
     * @throws DuplicateIdException if the ID is already used
     */
    void add(MenuItem item) throws DuplicateIdException;

    /**
     * Finds an item by ID.
     * @param id the item ID
     * @return the item, or null if not found
     */
    MenuItem find(String id);

    /** @return all items in the order they were added */
    List<MenuItem> findAll();

    /**
     * Removes an item.
     * @param id the item ID
     */
    void remove(String id);

    /**
     * Loads data from storage.
     * @return a list of messages about damaged lines that were skipped (empty if all good)
     * @throws IOException if the file cannot be read
     */
    List<String> load() throws IOException;

    /**
     * Saves all data to storage.
     * @throws IOException if the file cannot be written
     */
    void save() throws IOException;
}
