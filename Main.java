import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        // Start autosave thread (multithreading)
        Thread autosave = new Thread(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    Thread.sleep(10000); // autosave every 10 seconds
                    manager.saveToFiles();
                    // you could show a log message in a real app
                }
            } catch (InterruptedException ignored) {}
        });
        autosave.setDaemon(true);
        autosave.start();

        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.println("Add product: name,category,price,qty");
                        String[] parts = sc.nextLine().split(",");
                        Product p = manager.addProduct(parts[0].trim(), parts[1].trim(),
                                Double.parseDouble(parts[2].trim()), Integer.parseInt(parts[3].trim()));
                        System.out.println("Added: " + p);
                        break;
                    case "2":
                        List<Product> all = manager.viewAllProducts();
                        all.forEach(System.out::println);
                        break;
                    case "3":
                        System.out.print("Enter product ID to update: ");
                        int upId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter name (or blank to skip): ");
                        String nm = sc.nextLine();
                        System.out.print("Enter category (or blank to skip): ");
                        String cat = sc.nextLine();
                        System.out.print("Enter price (or blank to skip): ");
                        String pr = sc.nextLine();
                        System.out.print("Enter quantity (or blank to skip): ");
                        String qt = sc.nextLine();
                        boolean ok = manager.updateProduct(upId,
                                nm.isEmpty() ? null : nm,
                                cat.isEmpty() ? null : cat,
                                pr.isEmpty() ? null : Double.parseDouble(pr),
                                qt.isEmpty() ? null : Integer.parseInt(qt));
                        System.out.println(ok ? "Updated." : "Not found.");
                        break;
                    case "4":
                        System.out.print("Enter product ID to delete: ");
                        int del = Integer.parseInt(sc.nextLine().trim());
                        System.out.println(manager.deleteProduct(del) ? "Deleted." : "Not found.");
                        break;
                    case "5":
                        System.out.print("Search by name: ");
                        String key = sc.nextLine();
                        manager.searchByName(key).forEach(System.out::println);
                        break;
                    case "6":
                        System.out.print("Enter product ID to sell: ");
                        int sid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter qty: ");
                        int sq = Integer.parseInt(sc.nextLine().trim());
                        boolean sold = manager.recordSale(sid, sq);
                        System.out.println(sold ? "Sale recorded." : "Insufficient stock.");
                        break;
                    case "7":
                        System.out.print("Enter product ID to purchase/receive: ");
                        int pid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter qty: ");
                        int pq = Integer.parseInt(sc.nextLine().trim());
                        manager.recordPurchase(pid, pq);
                        System.out.println("Stock updated.");
                        break;
                    case "8":
                        System.out.println("Sales history:");
                        manager.viewSales().forEach(System.out::println);
                        break;
                    case "9":
                        System.out.println("Total inventory value: ₹" + manager.totalInventoryValue());
                        break;
                    case "10":
                        System.out.println("Low stock items (threshold " + manager.getLowStockThreshold() + "):");
                        manager.lowStockProducts().forEach(System.out::println);
                        break;
                    case "11":
                        System.out.println("Top sellers:");
                        manager.topSellingProducts(5).forEach(System.out::println);
                        break;
                    case "12":
                        manager.saveToFiles();
                        System.out.println("Saved.");
                        break;
                    case "g":
                        // Launch GUI window
                        javax.swing.SwingUtilities.invokeLater(() -> new InventoryGUI(manager).setVisible(true));
                        System.out.println("GUI launched.");
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // cleanup
        autosave.interrupt();
        manager.saveToFiles();
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n--- Inventory Menu ---");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Search Product");
        System.out.println("6. Record Sale");
        System.out.println("7. Record Purchase");
        System.out.println("8. View Transaction History");
        System.out.println("9. Total Inventory Value");
        System.out.println("10. Low Stock Items");
        System.out.println("11. Top Selling Products");
        System.out.println("12. Save Now");
        System.out.println("g. Launch GUI");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }
}

