import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    public static void saveProducts(List<Product> products, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(new ArrayList<>(products));
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Product> loadProducts(String filename) throws IOException, ClassNotFoundException {
        File f = new File(filename);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<Product>) ois.readObject();
        }
    }

    public static void saveSales(List<Sale> sales, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(new ArrayList<>(sales));
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Sale> loadSales(String filename) throws IOException, ClassNotFoundException {
        File f = new File(filename);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<Sale>) ois.readObject();
        }
    }
}

