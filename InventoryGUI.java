/*import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class InventoryGUI extends JFrame {
    private final InventoryManager manager;
    private final DefaultTableModel tableModel;

    public InventoryGUI(InventoryManager manager) {
        super("Inventory System");
        this.manager = manager;
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("Refresh");
        JButton addBtn = new JButton("Add");
        JButton sellBtn = new JButton("Sell");
        JButton buyBtn = new JButton("Purchase");
        JButton saveBtn = new JButton("Save");
        JTextField searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        top.add(refreshBtn);
        top.add(addBtn);
        top.add(sellBtn);
        top.add(buyBtn);
        top.add(saveBtn);
        top.add(searchField);
        top.add(searchBtn);

        String[] cols = {"ID", "Name", "Category", "Price", "Qty"};
        tableModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scp = new JScrollPane(table);

        add(top, BorderLayout.NORTH);
        add(scp, BorderLayout.CENTER);

        refreshBtn.addActionListener(e -> refresh());
        saveBtn.addActionListener(e -> { manager.saveToFiles(); JOptionPane.showMessageDialog(this, "Saved"); });
        searchBtn.addActionListener(e -> {
            String k = searchField.getText().trim();
            tableModel.setRowCount(0);
            manager.searchByName(k).forEach(p -> tableModel.addRow(new Object[]{p.getId(), p.getName(), p.getCategory(), p.getPrice(), p.getQuantity()}));
        });

        addBtn.addActionListener(e -> {
            JTextField nameF = new JTextField();
            JTextField catF = new JTextField();
            JTextField priceF = new JTextField();
            JTextField qtyF = new JTextField();
            Object[] form = {"Name:", nameF, "Category:", catF, "Price:", priceF, "Quantity:", qtyF};
            int opt = JOptionPane.showConfirmDialog(this, form, "Add Product", JOptionPane.OK_CANCEL_OPTION);
            if (opt == JOptionPane.OK_OPTION) {
                try {
                    Product p = manager.addProduct(nameF.getText(), catF.getText(), Double.parseDouble(priceF.getText()), Integer.parseInt(qtyF.getText()));
                    JOptionPane.showMessageDialog(this, "Added: " + p);
                    refresh();
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
            }
        });

        sellBtn.addActionListener(e -> {
            String idS = JOptionPane.showInputDialog(this, "Product ID to sell:");
            String qS = JOptionPane.showInputDialog(this, "Quantity:");
            try {
                boolean ok = manager.recordSale(Integer.parseInt(idS), Integer.parseInt(qS));
                JOptionPane.showMessageDialog(this, ok ? "Sale recorded." : "Insufficient stock.");
                refresh();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });

        buyBtn.addActionListener(e -> {
            String idS = JOptionPane.showInputDialog(this, "Product ID to receive:");
            String qS = JOptionPane.showInputDialog(this, "Quantity:");
            try {
                manager.recordPurchase(Integer.parseInt(idS), Integer.parseInt(qS));
                JOptionPane.showMessageDialog(this, "Stock updated.");
                refresh();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });

        refresh();
    }

    private void refresh() {
        tableModel.setRowCount(0);
*/
// Updated InventoryGUI.java with more appealing UI using colors, fonts, layout

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InventoryGUI extends JFrame {
    private final InventoryManager manager;
    private final DefaultTableModel tableModel;

    public InventoryGUI(InventoryManager manager) {
        super("Inventory System - Enhanced UI");
        this.manager = manager;

        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // THEME COLORS
        Color bg = new Color(245, 245, 255);
        Color panelColor = new Color(220, 230, 255);
        Color accent = new Color(80, 120, 200);
        Color textColor = new Color(30, 30, 60);

        getContentPane().setBackground(bg);

        // HEADER PANEL ---------------------------------------------------------
        JPanel header = new JPanel();
        header.setBackground(accent);
        header.setPreferredSize(new Dimension(1000, 60));

        JLabel title = new JLabel("Inventory Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header, BorderLayout.NORTH);

        // TOP BUTTON PANEL -----------------------------------------------------
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        top.setBackground(panelColor);

        JButton refreshBtn = styledButton("Refresh", accent);
        JButton addBtn = styledButton("Add", accent);
        JButton sellBtn = styledButton("Sell", accent);
        JButton buyBtn = styledButton("Purchase", accent);
        JButton saveBtn = styledButton("Save", accent);

        JTextField searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JButton searchBtn = styledButton("Search", accent);

        top.add(refreshBtn);
        top.add(addBtn);
        top.add(sellBtn);
        top.add(buyBtn);
        top.add(saveBtn);
        top.add(searchField);
        top.add(searchBtn);

        add(top, BorderLayout.SOUTH);

        // TABLE ---------------------------------------------------------------
        String[] cols = {"ID", "Name", "Category", "Price", "Qty"};
        tableModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(tableModel);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(accent);
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        // BUTTON ACTIONS ------------------------------------------------------
        refreshBtn.addActionListener(e -> refresh());
        saveBtn.addActionListener(e -> { manager.saveToFiles(); JOptionPane.showMessageDialog(this, "Saved"); });

        searchBtn.addActionListener(e -> {
            String k = searchField.getText().trim();
            tableModel.setRowCount(0);
            manager.searchByName(k).forEach(p -> tableModel.addRow(new Object[]{p.getId(), p.getName(), p.getCategory(), p.getPrice(), p.getQuantity()}));
        });

        addBtn.addActionListener(e -> showAddDialog());
        sellBtn.addActionListener(e -> showSellDialog());
        buyBtn.addActionListener(e -> showBuyDialog());

        refresh();
    }

    // Stylish button
    private JButton styledButton(String text, Color accent) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setBackground(accent);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        return btn;
    }

    // Refresh table
    private void refresh() {
        tableModel.setRowCount(0);
        manager.viewAllProducts().forEach(p -> tableModel.addRow(new Object[]{p.getId(), p.getName(), p.getCategory(), p.getPrice(), p.getQuantity()}));

        if (!manager.lowStockProducts().isEmpty()) {
            StringBuilder sb = new StringBuilder("Low stock:\n");
            manager.lowStockProducts().forEach(p -> sb.append(p).append("\n"));
            JOptionPane.showMessageDialog(this, sb.toString());
        }
    }

    private void showAddDialog() {
        JTextField nameF = new JTextField();
        JTextField catF = new JTextField();
        JTextField priceF = new JTextField();
        JTextField qtyF = new JTextField();

        Object[] form = {"Name:", nameF, "Category:", catF, "Price:", priceF, "Quantity:", qtyF};

        int opt = JOptionPane.showConfirmDialog(this, form, "Add Product", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                Product p = manager.addProduct(nameF.getText(), catF.getText(), Double.parseDouble(priceF.getText()), Integer.parseInt(qtyF.getText()));
                JOptionPane.showMessageDialog(this, "Added: " + p);
                refresh();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        }
    }

    private void showSellDialog() {
        String idS = JOptionPane.showInputDialog(this, "Product ID to sell:");
        String qS = JOptionPane.showInputDialog(this, "Quantity:");
        try {
            boolean ok = manager.recordSale(Integer.parseInt(idS), Integer.parseInt(qS));
            JOptionPane.showMessageDialog(this, ok ? "Sale recorded." : "Insufficient stock.");
            refresh();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void showBuyDialog() {
        String idS = JOptionPane.showInputDialog(this, "Product ID to receive:");
        String qS = JOptionPane.showInputDialog(this, "Quantity:");
        try {
            manager.recordPurchase(Integer.parseInt(idS), Integer.parseInt(qS));
            JOptionPane.showMessageDialog(this, "Stock updated.");
            refresh();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }
}

