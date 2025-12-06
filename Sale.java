import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Sale implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int productId;
    private final String productName;
    private final int quantitySold;
    private final double totalPrice;
    private final LocalDateTime timestamp;

    public Sale(int productId, String productName, int quantitySold, double totalPrice) {
        this.productId = productId;
        this.productName = productName;
        this.quantitySold = quantitySold;
        this.totalPrice = totalPrice;
        this.timestamp = LocalDateTime.now();
    }

    public int getProductId() { return productId; }
    public int getQuantitySold() { return quantitySold; }
    public double getTotalPrice() { return totalPrice; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("[%s] Product %d (%s) sold x%d => ₹%.2f",
                timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                productId, productName, quantitySold, totalPrice);
    }
}

