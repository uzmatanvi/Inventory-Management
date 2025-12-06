import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final AtomicInteger idCounter = new AtomicInteger(1000);

    private final int id;
    private String name;
    private String category;
    private double price;
    private int quantity;

    public Product(String name, String category, double price, int quantity) {
        this.id = idCounter.getAndIncrement();
        setName(name);
        setCategory(category);
        setPrice(price);
        setQuantity(quantity);
    }

    // For loading from file (if you want to keep ID continuity, consider reading/writing static counter separately)
    public Product(int id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name required");
        this.name = name.trim();
    }

    public void setCategory(String category) {
        this.category = (category == null ? "General" : category.trim());
    }

    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        this.quantity = quantity;
    }

    public void changeQuantity(int delta) {
        int newQ = this.quantity + delta;
        if (newQ < 0) throw new IllegalArgumentException("Insufficient stock");
        this.quantity = newQ;
    }

    @Override
    public String toString() {
        return String.format("ID:%d | %s | %s | ₹%.2f | Qty:%d", id, name, category, price, quantity);
    }
}

