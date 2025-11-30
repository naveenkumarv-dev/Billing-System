import java.io.*;
import java.util.*;

// Product class
class Product {
    private int productId;
    private String name;
    private double price;

    public Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return productId + "," + name + "," + price;
    }
}

// DAO class for file operations
class FileDAO {
    private static final String PRODUCT_FILE = "products.txt";
    private static final String BILL_FILE = "bills.txt";

    // Add product to file
    public void addProduct(Product p) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PRODUCT_FILE, true))) {
            bw.write(p.toString());
            bw.newLine();
            System.out.println("Product added successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // View all products
    public void viewProducts() {
        File file = new File(PRODUCT_FILE);
        if (!file.exists()) {
            System.out.println("No products found.");
            return;
        }

        System.out.println("\n--- PRODUCT LIST ---");
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] + " | Name: " + data[1] + " | Price: " + data[2]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Generate bill
    public void generateBill(int productId, int quantity) {
        File file = new File(PRODUCT_FILE);
        if (!file.exists()) {
            System.out.println("No products found.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int pid = Integer.parseInt(data[0]);
                String name = data[1];
                double price = Double.parseDouble(data[2]);

                if (pid == productId) {
                    double total = price * quantity;
                    System.out.println("\n--- BILL GENERATED ---");
                    System.out.println("Product: " + name);
                    System.out.println("Quantity: " + quantity);
                    System.out.println("Total: Rs." + total);

                    // Store bill in bills.txt
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(BILL_FILE, true))) {
                        bw.write(productId + "," + name + "," + quantity + "," + total);
                        bw.newLine();
                    }
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Product ID not found.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // View all bills (optional)
    public void viewBills() {
        File file = new File(BILL_FILE);
        if (!file.exists()) {
            System.out.println("No bills found.");
            return;
        }

        System.out.println("\n--- BILL LIST ---");
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Product ID: " + data[0] + " | Name: " + data[1] + " | Quantity: " + data[2] + " | Total: " + data[3]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

// Main program
public class BillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileDAO dao = new FileDAO();

        while (true) {
            System.out.println("\n--- BILLING SYSTEM ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Generate Bill");
            System.out.println("4. View Bills");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (ch) {
                case 1:
                    System.out.print("Product ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = Double.parseDouble(sc.nextLine());
                    Product p = new Product(id, name, price);
                    dao.addProduct(p);
                    break;

                case 2:
                    dao.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int pid = Integer.parseInt(sc.nextLine());
                    System.out.print("Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine());
                    dao.generateBill(pid, qty);
                    break;

                case 4:
                    dao.viewBills();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Enter 1-5.");
            }
        }
    }
}
