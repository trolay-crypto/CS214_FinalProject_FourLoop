package storage;
// Handles CSV file persistence of menu items.
import exceptions.DuplicateIdException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.MenuItem;
import model.MenuItemFactory;

/** Keeps the menu in memory and saves it to a CSV text file. */
public class FileMenuStore implements MenuStore {

    private final Path file;
    private final Map<String, MenuItem> items = new LinkedHashMap<>();

    /**
     * Creates a store for the given file.
     * @param file the CSV file path
     */
    public FileMenuStore(Path file) {
        this.file = file;
    }

    @Override
    public void add(MenuItem item) throws DuplicateIdException {
        if (items.containsKey(item.getId())) {
            throw new DuplicateIdException(item.getId());
        }
        items.put(item.getId(), item);
    }

    @Override
    public MenuItem find(String id) { return items.get(id); }

    @Override
    public List<MenuItem> findAll() { return new ArrayList<>(items.values()); }

    @Override
    public void remove(String id) { items.remove(id); }

    @Override
    public List<String> load() throws IOException {
        items.clear();
        List<String> problems = new ArrayList<>();
        if (!Files.exists(file)) {
            return problems;
        }
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (line.trim().isEmpty() || line.startsWith("#")) continue;
                try {
                    String[] p = line.split(",", -1);
                    if (p.length != 6) {
                        throw new IllegalArgumentException("expected 6 fields but found " + p.length);
                    }
                    MenuItem item = MenuItemFactory.create(p[0], p[1], p[2], p[3], p[5]);
                    item.setAvailable(Boolean.parseBoolean(p[4].trim()));
                    add(item);
                } catch (IllegalArgumentException | DuplicateIdException e) {
                    problems.add(file.getFileName() + " line " + lineNo + " skipped: " + e.getMessage());
                }
            }
        }
        return problems;
    }

    @Override
    public void save() throws IOException {
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            writer.write("# type,id,name,basePrice,available,extra");
            writer.newLine();
            for (MenuItem item : items.values()) {
                writer.write(item.toCsv());
                writer.newLine();
            }
        }
    }
}
