package storage;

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
import model.Order;

/** Keeps orders in memory and saves them to a CSV text file. */
public class FileOrderStore implements OrderStore {

    private final Path file;
    private final MenuStore menuStore;
    private final Map<String, Order> orders = new LinkedHashMap<>();

    /**
     * Creates a store for the given file.
     * @param file the CSV file path
     * @param menuStore the menu, used to turn saved item IDs back into items
     */
    public FileOrderStore(Path file, MenuStore menuStore) {
        this.file = file;
        this.menuStore = menuStore;
    }

    @Override
    public void add(Order order) throws DuplicateIdException {
        if (orders.containsKey(order.getOrderId())) {
            throw new DuplicateIdException(order.getOrderId());
        }
        orders.put(order.getOrderId(), order);
    }

    @Override
    public Order find(String id) { return orders.get(id); }

    @Override
    public List<Order> findAll() { return new ArrayList<>(orders.values()); }

    @Override
    public void remove(String id) { orders.remove(id); }

    @Override
    public String nextOrderId() {
        int max = 0;
        for (String id : orders.keySet()) {
            try {
                max = Math.max(max, Integer.parseInt(id.substring(id.indexOf('-') + 1)));
            } catch (NumberFormatException e) {
                // an ID with a different style is ignored when counting
            }
        }
        return String.format("O-%03d", max + 1);
    }

    @Override
    public List<String> load() throws IOException {
        orders.clear();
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
                    if (p.length != 5) {
                        throw new IllegalArgumentException("expected 5 fields but found " + p.length);
                    }
                    Order order = new Order(p[0], p[1]);
                    order.setStatus(Order.Status.valueOf(p[2].trim()));
                    order.setDiscountPercent(Double.parseDouble(p[3].trim()));
                    for (String part : p[4].split(";")) {
                        if (part.trim().isEmpty()) continue;
                        String[] pair = part.split(":");
                        MenuItem item = menuStore.find(pair[0].trim());
                        if (item == null) {
                            throw new IllegalArgumentException("unknown item ID " + pair[0]);
                        }
                        order.restoreItem(item, Integer.parseInt(pair[1].trim()));
                    }
                    add(order);
                } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException | DuplicateIdException e) {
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
            writer.write("# orderId,customer,status,discountPercent,itemId:qty;itemId:qty");
            writer.newLine();
            for (Order order : orders.values()) {
                writer.write(order.toCsv());
                writer.newLine();
            }
        }
    }
}
