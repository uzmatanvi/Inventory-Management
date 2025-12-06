import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class InventoryManager {
    private final List<Product> products = Collections.synchronizedList(new ArrayList<>());
    private final List<Sale> sales = Collections.synchronizedList(new ArrayList<>());
    private final String productsFile = "products.dat";
    private final String salesFile = "sales.dat";
    private int lowStockThreshold = 5;

    public InventoryManager() {
        loadFromFiles();
    }

    // CRUD
    public synchronized Product addProduct(String name, String category, double price, int quantity) {
        Product p = new Product(name, category, price, quantity);
        products.add(p);
        return p;
    }

    public synchronized boolean updateProduct(int id, String name, String category, Double price, Integer quantity) {
        Product p = findById(id);
        if (p == null) return false;
        if (name != null && !name.trim().isEmpty()) p.setName(name);
        if (category != null) p.setCategory(category);
        if (price != null) p.setPrice(price);
        if (quantity != null) p.setQuantity(quantity);
        return true;
    }

    public synchronized boolean deleteProduct(int id) {
        return products.removeIf(p -> p.getId() == id);
    }

    public synchronized Product findById(int id) {
        for (Product p : products) if (p.getId() == id) return p;
        return null;
    }

    public synchronized List<Product> searchByName(String keyword) {
        String k = keyword.toLowerCase();
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public synchronized List<Product> viewAllProducts() {
        return new ArrayList<>(products);
    }

    // Sales & stock
    public synchronized boolean recordSale(int productId, int qty) {
        Product p = findById(productId);
        if (p == null) throw new NoSuchElementException("Product not found");
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        if (p.getQuantity() < qty) return false;
        p.changeQuantity(-qty);
        Sale s = new Sale(productId, p.getName(), qty, qty * p.getPrice());
        sales.add(s);
        return true;
    }

    public synchronized void recordPurchase(int productId, int qty) {
        Product p = findById(productId);
        if (p == null) throw new NoSuchElementException("Product not found");
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        p.changeQuantity(qty);
    }

    // Reports
    public synchronized double totalInventoryValue() {
        return products.stream().mapToDouble(p -> p.getPrice() * p.getQuantity()).sum();
    }

    public synchronized List<Product> lowStockProducts() {
        return products.stream().filter(p -> p.getQuantity() < lowStockThreshold).collect(Collectors.toList());
    }

    public synchronized List<Sale> viewSales() {
        return new ArrayList<>(sales);
    }

    public synchronized List<Product> topSellingProducts(int topN) {
        Map<Integer, Integer> soldMap = new HashMap<>();
        for (Sale s : sales) soldMap.merge(s.getProductId(), s.getQuantitySold(), Integer::sum);
        return soldMap.entrySet().stream()
                .sorted((a,b) -> b.getValue().compareTo(a.getValue()))
                .limit(topN)
                .map(e -> findById(e.getKey()))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    // Persistence
    public synchronized void saveToFiles() {
        try {
            FileHandler.saveProducts(products, productsFile);
            FileHandler.saveSales(sales, salesFile);
        } catch (IOException e) {
            System.err.println("Save failed: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private synchronized void loadFromFiles() {
        try {
            List<Product> loaded = FileHandler.loadProducts(productsFile);
            products.clear();
            products.addAll(loaded);

            List<Sale> loadedSales = FileHandler.loadSales(salesFile);
            sales.clear();
            sales.addAll(loadedSales);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No previous data found or failed to load: " + e.getMessage());
        }
    }

    public synchronized void setLowStockThreshold(int t) { this.lowStockThreshold = t; }
    public synchronized int getLowStockThreshold() { return lowStockThreshold; }
}

