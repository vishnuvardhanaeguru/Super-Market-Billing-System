import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;

// Main Supermarket Billing System
public class SupermarketBillingSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Product> inventory = new ArrayList<>();
    private static List<Bill> bills = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static int billCounter = 1000;
    
    public static void main(String[] args) {
        initializeSampleData();
        login();
    }
    
    private static void login() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║   SUPERMARKET BILLING SYSTEM - LOGIN     ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        System.out.println("1. Admin Login");
        System.out.println("2. Cashier Login");
        System.out.println("3. Exit");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: 
                if (authenticate("admin", "admin123")) {
                    adminMenu();
                } else {
                    System.out.println("Invalid credentials!");
                    login();
                }
                break;
            case 2:
                if (authenticate("cashier", "cash123")) {
                    cashierMenu();
                } else {
                    System.out.println("Invalid credentials!");
                    login();
                }
                break;
            case 3:
                System.out.println("Thank you! Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid choice!");
                login();
        }
    }
    
    private static boolean authenticate(String expectedUser, String expectedPass) {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        return username.equals(expectedUser) && password.equals(expectedPass);
    }
    
    private static void adminMenu() {
        while (true) {
            System.out.println("\n╔═══════════════════════════════════════════╗");
            System.out.println("║          ADMIN DASHBOARD                 ║");
            System.out.println("╚═══════════════════════════════════════════╝");
            System.out.println("1. Add New Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View All Products");
            System.out.println("5. Search Product");
            System.out.println("6. View All Bills");
            System.out.println("7. View Sales Report");
            System.out.println("8. View Low Stock Products");
            System.out.println("9. Manage Customers");
            System.out.println("10. Logout");
            
            int choice = getIntInput("Enter choice: ");
            
            switch (choice) {
                case 1: addProduct(); break;
                case 2: updateProduct(); break;
                case 3: deleteProduct(); break;
                case 4: viewAllProducts(); break;
                case 5: searchProduct(); break;
                case 6: viewAllBills(); break;
                case 7: viewSalesReport(); break;
                case 8: viewLowStock(); break;
                case 9: manageCustomers(); break;
                case 10: login(); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void cashierMenu() {
        while (true) {
            System.out.println("\n╔═══════════════════════════════════════════╗");
            System.out.println("║          CASHIER DASHBOARD               ║");
            System.out.println("╚═══════════════════════════════════════════╝");
            System.out.println("1. Create New Bill");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. View Today's Bills");
            System.out.println("5. Logout");
            
            int choice = getIntInput("Enter choice: ");
            
            switch (choice) {
                case 1: createBill(); break;
                case 2: viewAllProducts(); break;
                case 3: searchProduct(); break;
                case 4: viewTodaysBills(); break;
                case 5: login(); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void addProduct() {
        System.out.println("\n--- Add New Product ---");
        System.out.print("Product Code: ");
        String code = scanner.nextLine();
        
        if (findProductByCode(code) != null) {
            System.out.println("✗ Product code already exists!");
            return;
        }
        
        System.out.print("Product Name: ");
        String name = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        double price = getDoubleInput("Price: ₹");
        int quantity = getIntInput("Quantity: ");
        int minStock = getIntInput("Minimum Stock Level: ");
        
        Product product = new Product(code, name, category, price, quantity, minStock);
        inventory.add(product);
        System.out.println("✓ Product added successfully!");
    }
    
    private static void updateProduct() {
        System.out.println("\n--- Update Product ---");
        System.out.print("Enter Product Code: ");
        String code = scanner.nextLine();
        
        Product product = findProductByCode(code);
        if (product == null) {
            System.out.println("✗ Product not found!");
            return;
        }
        
        System.out.println("Current Details: " + product);
        System.out.println("\n1. Update Price");
        System.out.println("2. Update Quantity");
        System.out.println("3. Update Name");
        System.out.println("4. Update Category");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1:
                double newPrice = getDoubleInput("New Price: ₹");
                product.setPrice(newPrice);
                System.out.println("✓ Price updated!");
                break;
            case 2:
                int newQty = getIntInput("New Quantity: ");
                product.setQuantity(newQty);
                System.out.println("✓ Quantity updated!");
                break;
            case 3:
                System.out.print("New Name: ");
                String newName = scanner.nextLine();
                product.setName(newName);
                System.out.println("✓ Name updated!");
                break;
            case 4:
                System.out.print("New Category: ");
                String newCategory = scanner.nextLine();
                product.setCategory(newCategory);
                System.out.println("✓ Category updated!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void deleteProduct() {
        System.out.println("\n--- Delete Product ---");
        System.out.print("Enter Product Code: ");
        String code = scanner.nextLine();
        
        Product product = findProductByCode(code);
        if (product == null) {
            System.out.println("✗ Product not found!");
            return;
        }
        
        System.out.println("Product: " + product.getName());
        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            inventory.remove(product);
            System.out.println("✓ Product deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static void viewAllProducts() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                           PRODUCT INVENTORY                              ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════════════╝");
        
        if (inventory.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        
        System.out.println(String.format("%-10s %-25s %-15s %-10s %-10s %-10s", 
            "Code", "Name", "Category", "Price(₹)", "Quantity", "Status"));
        System.out.println("─".repeat(95));
        
        for (Product p : inventory) {
            String status = p.getQuantity() <= p.getMinStock() ? "LOW STOCK" : "In Stock";
            System.out.println(String.format("%-10s %-25s %-15s %-10.2f %-10d %-10s",
                p.getCode(), p.getName(), p.getCategory(), 
                p.getPrice(), p.getQuantity(), status));
        }
    }
    
    private static void searchProduct() {
        System.out.println("\n--- Search Product ---");
        System.out.println("1. Search by Code");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Category");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1:
                System.out.print("Enter Product Code: ");
                String code = scanner.nextLine();
                Product p = findProductByCode(code);
                if (p != null) {
                    System.out.println("\n" + p.getDetailedInfo());
                } else {
                    System.out.println("Product not found!");
                }
                break;
            case 2:
                System.out.print("Enter Product Name: ");
                String name = scanner.nextLine();
                searchByName(name);
                break;
            case 3:
                System.out.print("Enter Category: ");
                String category = scanner.nextLine();
                searchByCategory(category);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void searchByName(String name) {
        List<Product> results = new ArrayList<>();
        for (Product p : inventory) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(p);
            }
        }
        
        if (results.isEmpty()) {
            System.out.println("No products found!");
        } else {
            System.out.println("\nSearch Results:");
            for (Product p : results) {
                System.out.println(p);
            }
        }
    }
    
    private static void searchByCategory(String category) {
        List<Product> results = new ArrayList<>();
        for (Product p : inventory) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                results.add(p);
            }
        }
        
        if (results.isEmpty()) {
            System.out.println("No products found in this category!");
        } else {
            System.out.println("\nProducts in " + category + ":");
            for (Product p : results) {
                System.out.println(p);
            }
        }
    }
    
    private static void createBill() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║          CREATE NEW BILL                 ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        
        System.out.print("Customer Name: ");
        String customerName = scanner.nextLine();
        System.out.print("Customer Phone: ");
        String customerPhone = scanner.nextLine();
        
        Customer customer = new Customer(customerName, customerPhone);
        customers.add(customer);
        
        Bill bill = new Bill(billCounter++, customer);
        
        while (true) {
            System.out.print("\nEnter Product Code (or 'done' to finish): ");
            String code = scanner.nextLine();
            
            if (code.equalsIgnoreCase("done")) {
                break;
            }
            
            Product product = findProductByCode(code);
            if (product == null) {
                System.out.println("✗ Product not found!");
                continue;
            }
            
            System.out.println("Product: " + product.getName() + " | Available: " + product.getQuantity());
            int qty = getIntInput("Enter Quantity: ");
            
            if (qty > product.getQuantity()) {
                System.out.println("✗ Insufficient stock! Available: " + product.getQuantity());
                continue;
            }
            
            BillItem item = new BillItem(product, qty);
            bill.addItem(item);
            product.setQuantity(product.getQuantity() - qty);
            
            System.out.println("✓ Item added to bill");
        }
        
        if (bill.getItems().isEmpty()) {
            System.out.println("No items in bill. Bill cancelled.");
            return;
        }
        
        System.out.print("\nApply Discount (%)? Enter 0 for no discount: ");
        double discount = getDoubleInput("");
        bill.setDiscount(discount);
        
        bills.add(bill);
        bill.printBill();
    }
    
    private static void viewAllBills() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                      ALL BILLS                               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
        
        if (bills.isEmpty()) {
            System.out.println("No bills found.");
            return;
        }
        
        System.out.println(String.format("%-10s %-20s %-20s %-12s %-10s", 
            "Bill No", "Customer", "Date", "Total(₹)", "Items"));
        System.out.println("─".repeat(80));
        
        for (Bill bill : bills) {
            System.out.println(String.format("%-10d %-20s %-20s %-12.2f %-10d",
                bill.getBillNumber(), bill.getCustomer().getName(),
                bill.getDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                bill.getFinalTotal(), bill.getItems().size()));
        }
    }
    
    private static void viewTodaysBills() {
        System.out.println("\n--- Today's Bills ---");
        LocalDateTime today = LocalDateTime.now();
        List<Bill> todaysBills = new ArrayList<>();
        
        for (Bill bill : bills) {
            if (bill.getDateTime().toLocalDate().equals(today.toLocalDate())) {
                todaysBills.add(bill);
            }
        }
        
        if (todaysBills.isEmpty()) {
            System.out.println("No bills for today.");
            return;
        }
        
        double totalSales = 0;
        for (Bill bill : todaysBills) {
            System.out.println(bill.getSummary());
            totalSales += bill.getFinalTotal();
        }
        
        System.out.println("\nTotal Bills: " + todaysBills.size());
        System.out.println("Total Sales: ₹" + String.format("%.2f", totalSales));
    }
    
    private static void viewSalesReport() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║          SALES REPORT                    ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        
        if (bills.isEmpty()) {
            System.out.println("No sales data available.");
            return;
        }
        
        double totalRevenue = 0;
        int totalItems = 0;
        Map<String, Integer> categoryWiseSales = new HashMap<>();
        
        for (Bill bill : bills) {
            totalRevenue += bill.getFinalTotal();
            for (BillItem item : bill.getItems()) {
                totalItems += item.getQuantity();
                String category = item.getProduct().getCategory();
                categoryWiseSales.put(category, 
                    categoryWiseSales.getOrDefault(category, 0) + item.getQuantity());
            }
        }
        
        System.out.println("Total Bills: " + bills.size());
        System.out.println("Total Revenue: ₹" + String.format("%.2f", totalRevenue));
        System.out.println("Total Items Sold: " + totalItems);
        System.out.println("Average Bill Value: ₹" + 
            String.format("%.2f", totalRevenue / bills.size()));
        
        System.out.println("\n--- Category-wise Sales ---");
        for (Map.Entry<String, Integer> entry : categoryWiseSales.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " items");
        }
    }
    
    private static void viewLowStock() {
        System.out.println("\n--- Low Stock Products ---");
        boolean found = false;
        
        for (Product p : inventory) {
            if (p.getQuantity() <= p.getMinStock()) {
                System.out.println(p);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("All products are adequately stocked.");
        }
    }
    
    private static void manageCustomers() {
        System.out.println("\n--- Customer List ---");
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        
        System.out.println(String.format("%-20s %-15s %-15s", "Name", "Phone", "Total Purchases"));
        System.out.println("─".repeat(60));
        
        for (Customer c : customers) {
            int purchases = 0;
            for (Bill b : bills) {
                if (b.getCustomer().getPhone().equals(c.getPhone())) {
                    purchases++;
                }
            }
            System.out.println(String.format("%-20s %-15s %-15d", 
                c.getName(), c.getPhone(), purchases));
        }
    }
    
    private static Product findProductByCode(String code) {
        for (Product p : inventory) {
            if (p.getCode().equalsIgnoreCase(code)) {
                return p;
            }
        }
        return null;
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
    
    private static void initializeSampleData() {
        inventory.add(new Product("P001", "Rice (1kg)", "Groceries", 60.00, 100, 20));
        inventory.add(new Product("P002", "Wheat Flour (1kg)", "Groceries", 50.00, 80, 15));
        inventory.add(new Product("P003", "Sugar (1kg)", "Groceries", 45.00, 60, 10));
        inventory.add(new Product("P004", "Cooking Oil (1L)", "Groceries", 150.00, 50, 10));
        inventory.add(new Product("P005", "Tea Powder (250g)", "Beverages", 120.00, 40, 10));
        inventory.add(new Product("P006", "Coffee Powder (200g)", "Beverages", 180.00, 30, 8));
        inventory.add(new Product("P007", "Milk (1L)", "Dairy", 60.00, 50, 15));
        inventory.add(new Product("P008", "Bread", "Bakery", 40.00, 25, 5));
        inventory.add(new Product("P009", "Biscuits", "Snacks", 30.00, 100, 20));
        inventory.add(new Product("P010", "Soap", "Personal Care", 35.00, 70, 15));
        inventory.add(new Product("P011", "Toothpaste", "Personal Care", 85.00, 60, 12));
        inventory.add(new Product("P012", "Shampoo (200ml)", "Personal Care", 150.00, 40, 10));
    }
}

// Product Class
class Product {
    private String code;
    private String name;
    private String category;
    private double price;
    private int quantity;
    private int minStock;
    
    public Product(String code, String name, String category, double price, int quantity, int minStock) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.minStock = minStock;
    }
    
    public String getDetailedInfo() {
        return "═════════════════════════════════\n" +
               "Product Code: " + code + "\n" +
               "Name: " + name + "\n" +
               "Category: " + category + "\n" +
               "Price: ₹" + price + "\n" +
               "Available Quantity: " + quantity + "\n" +
               "Minimum Stock: " + minStock + "\n" +
               "═════════════════════════════════";
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (₹%.2f) - Qty: %d", code, name, price, quantity);
    }
    
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public int getMinStock() { return minStock; }
    
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}

// Customer Class
class Customer {
    private String name;
    private String phone;
    
    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    
    public String getName() { return name; }
    public String getPhone() { return phone; }
}

// Bill Item Class
class BillItem {
    private Product product;
    private int quantity;
    private double totalPrice;
    
    public BillItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.totalPrice = product.getPrice() * quantity;
    }
    
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotalPrice() { return totalPrice; }
}

// Bill Class
class Bill {
    private int billNumber;
    private Customer customer;
    private List<BillItem> items;
    private LocalDateTime dateTime;
    private double subtotal;
    private double discount;
    private double tax;
    private double finalTotal;
    
    public Bill(int billNumber, Customer customer) {
        this.billNumber = billNumber;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.dateTime = LocalDateTime.now();
        this.discount = 0;
    }
    
    public void addItem(BillItem item) {
        items.add(item);
        calculateTotals();
    }
    
    public void setDiscount(double discountPercent) {
        this.discount = discountPercent;
        calculateTotals();
    }
    
    private void calculateTotals() {
        subtotal = 0;
        for (BillItem item : items) {
            subtotal += item.getTotalPrice();
        }
        
        double discountAmount = subtotal * (discount / 100);
        tax = (subtotal - discountAmount) * 0.05; // 5% GST
        finalTotal = subtotal - discountAmount + tax;
    }
    
    public void printBill() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        SUPERMARKET BILL                                  ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════════════╝");
        System.out.println("Bill Number: " + billNumber);
        System.out.println("Date: " + dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("Customer: " + customer.getName() + " | Phone: " + customer.getPhone());
        System.out.println("─".repeat(79));
        System.out.println(String.format("%-10s %-25s %-10s %-10s %-12s", 
            "Code", "Item", "Price", "Qty", "Total"));
        System.out.println("─".repeat(79));
        
        for (BillItem item : items) {
            System.out.println(String.format("%-10s %-25s %-10.2f %-10d %-12.2f",
                item.getProduct().getCode(),
                item.getProduct().getName(),
                item.getProduct().getPrice(),
                item.getQuantity(),
                item.getTotalPrice()));
        }
        
        System.out.println("─".repeat(79));
        System.out.println(String.format("%67s ₹%.2f", "Subtotal:", subtotal));
        if (discount > 0) {
            System.out.println(String.format("%67s -₹%.2f", 
                "Discount (" + discount + "%):", subtotal * (discount / 100)));
        }
        System.out.println(String.format("%67s ₹%.2f", "GST (5%):", tax));
        System.out.println("═".repeat(79));
        System.out.println(String.format("%67s ₹%.2f", "TOTAL:", finalTotal));
        System.out.println("═".repeat(79));
        System.out.println("                    Thank you for shopping with us!                        ");
        System.out.println("═══════════════════════════════════════════════════════════════════════════\n");
    }
    
    public String getSummary() {
        return String.format("Bill #%d | %s | ₹%.2f | %d items", 
            billNumber, customer.getName(), finalTotal, items.size());
    }
    
    public int getBillNumber() { return billNumber; }
    public Customer getCustomer() { return customer; }
    public List<BillItem> getItems() { return items; }
    public LocalDateTime getDateTime() { return dateTime; }
    public double getFinalTotal() { return finalTotal; }
}