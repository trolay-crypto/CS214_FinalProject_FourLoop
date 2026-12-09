package gui;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Order;
import storage.OrderStore;


/** Screen 3: view, search, update, and delete placed orders. */
public class HistoryPanel extends JPanel {


    private final OrderStore orderStore;
    private final JTextField searchField = new JTextField(14);
    private final DefaultTableModel tableModel =
            GuiUtil.readOnlyModel("Order ID", "Customer", "Status", "Items", "Total");
    private final JTable orderTable = new JTable(tableModel);
    private final JTextArea detailArea = new JTextArea(6, 30);


    /**
     * Builds the screen.
     * @param orderStore where orders are kept
     */
    public HistoryPanel(OrderStore orderStore) {
        this.orderStore = orderStore;
        setLayout(new BorderLayout(8, 8));


        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Show All");
        top.add(new JLabel("Search by order ID or customer:"));
        top.add(searchField);
        top.add(searchButton);
        top.add(clearButton);
        add(top, BorderLayout.NORTH);


        orderTable.setAutoCreateRowSorter(true);
        detailArea.setEditable(false);
        add(new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(orderTable), new JScrollPane(detailArea)),
                BorderLayout.CENTER);


        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton servedButton = new JButton("Mark Served");
        JButton cancelButton = new JButton("Cancel Order");
        JButton deleteButton = new JButton("Delete Order");
        bottom.add(servedButton);
        bottom.add(cancelButton);
        bottom.add(deleteButton);
        add(bottom, BorderLayout.SOUTH);


        searchButton.addActionListener(e -> refresh());
        searchField.addActionListener(e -> refresh());
        clearButton.addActionListener(e -> { searchField.setText(""); refresh(); });
        orderTable.getSelectionModel().addListSelectionListener(e -> showDetails());
        servedButton.addActionListener(e -> changeStatus(Order.Status.SERVED));
        cancelButton.addActionListener(e -> changeStatus(Order.Status.CANCELLED));
        deleteButton.addActionListener(e -> deleteOrder());


        applyHistoryButtonColors(servedButton, cancelButton, deleteButton, searchButton, clearButton);
        refresh();
    }


    private void applyHistoryButtonColors(
            JButton markServedButton,
            JButton cancelOrderButton,
            JButton deleteOrderButton,
            JButton searchButton,
            JButton showAllButton
    ) {
        styleButton(markServedButton, new Color(13, 148, 136), Color.WHITE);  // Teal - Mark Served
        styleButton(cancelOrderButton, new Color(217, 119, 6), Color.WHITE);  // Amber - Cancel Order
        styleButton(deleteOrderButton, new Color(220, 38, 38), Color.WHITE);  // Red - Delete Order
        styleButton(searchButton, new Color(79, 70, 229), Color.WHITE);      // Indigo - Search
        styleButton(showAllButton, new Color(100, 116, 139), Color.WHITE);   // Slate - Show All
    }


    private void styleButton(JButton button, Color background, Color foreground) {
        if (button == null) {
            return;
        }
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setOpaque(true);
    }


    /** Reloads the table from the store, applying the search text. */
    public void refresh() {
        tableModel.setRowCount(0);
        detailArea.setText("");
        String key = searchField.getText().trim().toLowerCase();
        for (Order order : orderStore.findAll()) {
            String text = (order.getOrderId() + " " + order.getCustomerName()).toLowerCase();
            if (key.isEmpty() || text.contains(key)) {
                tableModel.addRow(new Object[]{order.getOrderId(), order.getCustomerName(), order.getStatus(),
                        order.getItemCount(), String.format("%.2f", order.getTotal())});
            }
        }
        if (tableModel.getRowCount() == 0) {
            detailArea.setText(orderStore.findAll().isEmpty()
                    ? "No orders yet.\nGo to the New Order tab, place an order, and it will appear here."
                    : "No orders match your search. Click Show All.");
        }
    }


    private void showDetails() {
        String id = GuiUtil.selectedId(orderTable, tableModel);
        Order order = id == null ? null : orderStore.find(id);
        if (order == null) {
            detailArea.setText("");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String line : order.getLineSummaries()) {
            sb.append(line).append('\n');
        }
        sb.append(String.format("%nSubtotal: %.2f%nDiscount: %.0f%%%nTotal: %.2f",
                order.getSubtotal(), order.getDiscountPercent(), order.getTotal()));
        detailArea.setText(sb.toString());
    }


    private Order selectedOrder() {
        String id = GuiUtil.selectedId(orderTable, tableModel);
        if (id == null) {
            GuiUtil.error(this, "Please select an order in the table first.");
            return null;
        }
        return orderStore.find(id);
    }


    private void changeStatus(Order.Status newStatus) {
        Order order = selectedOrder();
        if (order == null) return;
        if (order.getStatus() != Order.Status.PENDING) {
            GuiUtil.error(this, "Only pending orders can be changed. This order is " + order.getStatus() + ".");
            return;
        }
        order.setStatus(newStatus);
        save();
        refresh();
    }


    private void deleteOrder() {
        Order order = selectedOrder();
        if (order == null) return;
        if (GuiUtil.confirm(this, "Delete order " + order.getOrderId() + "?")) {
            orderStore.remove(order.getOrderId());
            save();
            refresh();
        }
    }


    private void save() {
        try {
            orderStore.save();
        } catch (IOException ex) {
            GuiUtil.error(this, "The orders could not be saved to the file. Please check the data folder.");
        }
    }
}