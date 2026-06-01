
package com.mycompany.bitsystem3;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Bitsystem3 {
    private static ArrayList<UserAccount> accounts = new ArrayList<>();
    private static ArrayList<InventoryItem> inventory = new ArrayList<>();
    private static ArrayList<Transaction> transactions = new ArrayList<>();
    private static ArrayList<Transaction> pendingTransactions = new ArrayList<>();
    private static HashMap<String, Double> customerCredits = new HashMap<>();
    private static UserAccount loggedInUser = null;

    public static void main(String[] args) {
        initializeDummyData();

        while (true) {
            String[] options = {"Login", "Sign Up", "Exit"};
            String choice = (String) JOptionPane.showInputDialog(
                    null,
                    "Welcome! Choose an option:",
                    "Main Menu",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == null || choice.equals("Exit")) {
                JOptionPane.showMessageDialog(null, "Goodbye!");
                break;
            }

            switch (choice) {
                case "Login" -> login();
                case "Sign Up" -> signUp();
            }
        }
    }

    // Initialize dummy data
    private static void initializeDummyData() {
        accounts.add(new UserAccount("admin", "admin123", "Admin", 0));
        accounts.add(new UserAccount("staff", "staff123", "Staff", 0));
        accounts.add(new UserAccount("john", "john123", "Customer", 500.0));

        inventory.add(new InventoryItem("Piattos", 10, 18.0));
        inventory.add(new InventoryItem("Bear Brand", 50, 24.0));
        inventory.add(new InventoryItem("Milo", 30, 15.0));

        customerCredits.put("john", 500.0); // Initialize customer credit
    }

    // Login functionality
    private static void login() {
        String username = JOptionPane.showInputDialog("Enter username:");
        String password = JOptionPane.showInputDialog("Enter password:");

        for (UserAccount account : accounts) {
            if (account.getUsername().equals(username) && account.getPassword().equals(password)) {
                loggedInUser = account;
                JOptionPane.showMessageDialog(null, "Login successful! Welcome, " + loggedInUser.getUsername());
                launchPanel();
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Invalid username or password!");
    }

    // Sign up functionality
    private static void signUp() {
        String username = JOptionPane.showInputDialog("Enter new username:");
        String password = JOptionPane.showInputDialog("Enter new password:");
        if (username != null && password != null) {
            accounts.add(new UserAccount(username, password, "Customer", 500.0));
            customerCredits.put(username, 500.0); // Assign default credit for new customers
            JOptionPane.showMessageDialog(null, "Account created successfully! You can now log in.");
        }
    }

    // Launch user-specific panel
    private static void launchPanel() {
        switch (loggedInUser.getRole()) {
            case "Admin" -> adminPanel();
            case "Staff" -> staffPanel();
            case "Customer" -> customerPanel();
        }
    }

    // Admin Panel
    private static void adminPanel() {
        String[] options = {"Manage Accounts", "Manage Inventory", "Generate Reports", "Manage Credit System", "Logout"};
        while (true) {
            String choice = (String) JOptionPane.showInputDialog(
                    null,
                    "Admin Panel - Choose an option:",
                    "Admin Panel",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == null || choice.equals("Logout")) break;

            switch (choice) {
                case "Manage Accounts" -> manageAccounts();
                case "Manage Inventory" -> manageInventory();
                case "Generate Reports" -> generateReports();
                case "Manage Credit System" -> manageCreditSystem();
            }
        }
    }

    // Manage Accounts: Add, Delete, View
    private static void manageAccounts() {
        String[] options = {"Add Account", "Delete Account", "View Accounts"};
        String choice = (String) JOptionPane.showInputDialog(
                null,
                "Manage Accounts - Choose an option:",
                "Manage Accounts",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {
            case "Add Account" -> addAccount();
            case "Delete Account" -> deleteAccount();
            case "View Accounts" -> viewAccounts();
        }
    }

    // Add a new account
    private static void addAccount() {
        String username = JOptionPane.showInputDialog("Enter username:");
        String password = JOptionPane.showInputDialog("Enter password:");
        String role = JOptionPane.showInputDialog("Enter role (Admin, Staff, Customer):");

        if (role != null && role.equalsIgnoreCase("Admin") || role.equalsIgnoreCase("Staff") || role.equalsIgnoreCase("Customer")) {
            accounts.add(new UserAccount(username, password, role, 500.0));
            if (role.equals("Customer")) {
                customerCredits.put(username, 500.0); // Initialize customer credit
            }
            JOptionPane.showMessageDialog(null, "Account added successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid role.");
        }
    }

    // Delete an account
    private static void deleteAccount() {
        String username = JOptionPane.showInputDialog("Enter username to delete:");
        accounts.removeIf(account -> account.getUsername().equals(username));
        customerCredits.remove(username);  // Remove credit record
        JOptionPane.showMessageDialog(null, "Account deleted successfully!");
    }

   private static void viewAccounts() {
    StringBuilder accountList = new StringBuilder("All Accounts:\n");
    
    // Loop through each account
    for (UserAccount account : accounts) {
        // Append account info without credit
        accountList.append(account.toString()).append("\n");
        
        // Append credit information separately
        accountList.append("Credit: ₱").append(customerCredits.get(account.getUsername())).append("\n");
    }
    
    // Show the account list with no credit duplication
    JOptionPane.showMessageDialog(null, accountList.toString(), "Accounts List", JOptionPane.INFORMATION_MESSAGE);
}


    // Manage Inventory: Add, Delete, View
    private static void manageInventory() {
        String[] options = {"Add Item", "Delete Item", "View Inventory"};
        String choice = (String) JOptionPane.showInputDialog(
                null,
                "Manage Inventory - Choose an option:",
                "Manage Inventory",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {
            case "Add Item" -> addItem();
            case "Delete Item" -> deleteItem();
            case "View Inventory" -> viewInventory();
        }
    }

    // Add a new item to the inventory
    private static void addItem() {
        String name = JOptionPane.showInputDialog("Enter item name:");
        int quantity = Integer.parseInt(JOptionPane.showInputDialog("Enter quantity:"));
        double price = Double.parseDouble(JOptionPane.showInputDialog("Enter price:"));

        inventory.add(new InventoryItem(name, quantity, price));
        JOptionPane.showMessageDialog(null, "Item added to inventory!");
    }

    // Delete an item from the inventory
    private static void deleteItem() {
        String name = JOptionPane.showInputDialog("Enter item name to remove:");
        inventory.removeIf(item -> item.getName().equals(name));
        JOptionPane.showMessageDialog(null, "Item removed from inventory!");
    }

    // View all items in the inventory
    private static void viewInventory() {
        StringBuilder inventoryList = new StringBuilder("Current Inventory:\n");
        for (InventoryItem item : inventory) {
            inventoryList.append(item).append("\n");
        }
        JOptionPane.showMessageDialog(null, inventoryList.toString(), "Inventory List", JOptionPane.INFORMATION_MESSAGE);
    }

    // Generate Reports
    private static void generateReports() {
        StringBuilder report = new StringBuilder();
        
        // Report header
        report.append("===== SALES REPORT =====\n")
              .append("Store Name: Example Store\n")
              .append("===================================\n");

        // Report for each inventory item
        report.append("Items Sold:\n");
        double totalRevenue = 0;
        for (InventoryItem item : inventory) {
            int totalSold = 0;
            double itemRevenue = 0;

            // Calculate total sales and revenue for each item
            for (Transaction transaction : transactions) {
                if (transaction.getItemName().equals(item.getName())) {
                    totalSold += transaction.getQuantity();
                    itemRevenue += transaction.getTotalPrice();
                }
            }

            // If the item has been sold, display its details
            if (totalSold > 0) {
                report.append(item.getName()).append(":\n")
                      .append("  Quantity Sold: ").append(totalSold).append("\n")
                      .append("  Total Revenue: ₱").append(String.format("%.2f", itemRevenue)).append("\n")
                      .append("  Average Price: ₱").append(String.format("%.2f", itemRevenue / totalSold)).append("\n")
                      .append("-----------------------------------\n");

                totalRevenue += itemRevenue;  // Add this item's revenue to the total revenue
            }
        }

        // Add total revenue for all sales
        report.append("===================================\n")
              .append("TOTAL SALES REVENUE: ₱").append(String.format("%.2f", totalRevenue)).append("\n")
              .append("===================================\n");

        // Add transaction details (summary of each transaction)
        report.append("Transaction Summary:\n");
        for (Transaction transaction : transactions) {
            report.append("Customer: ").append(transaction.getCustomerName()).append("\n")
                  .append("Item: ").append(transaction.getItemName()).append("\n")
                  .append("Quantity: ").append(transaction.getQuantity()).append("\n")
                  .append("Total Price: ₱").append(String.format("%.2f", transaction.getTotalPrice())).append("\n")
                  .append("Status: ").append(transaction.getStatus()).append("\n")
                  .append("-----------------------------------\n");
        }

        // Show the complete report to the user
        JOptionPane.showMessageDialog(null, report.toString(), "Sales Report", JOptionPane.INFORMATION_MESSAGE);
    }

    // Manage Credit System
    private static void manageCreditSystem() {
        String username = JOptionPane.showInputDialog("Enter username to reset credit:");
        double newCredit = Double.parseDouble(JOptionPane.showInputDialog("Enter new credit balance:"));
        if (customerCredits.containsKey(username)) {
            customerCredits.put(username, newCredit);
            JOptionPane.showMessageDialog(null, "Credit balance updated!");
        } else {
            JOptionPane.showMessageDialog(null, "Customer not found.");
        }
    }

    // Staff Panel
    private static void staffPanel() {
        while (true) {
            String[] options = {"View Products", "Process Pending Transactions", "Change Password", "Logout"};
            String choice = (String) JOptionPane.showInputDialog(
                    null,
                    "Staff Panel - Choose an option:",
                    "Staff Panel",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == null || choice.equals("Logout")) break;

            switch (choice) {
                case "View Products" -> viewProducts();
                case "Process Pending Transactions" -> processPendingTransactions();
                case "Change Password" -> changeStaffPassword();
            }
        }
    }

    // View Products
    private static void viewProducts() {
        StringBuilder productList = new StringBuilder("Available Products:\n");
        for (InventoryItem item : inventory) {
            productList.append(item).append("\n");
        }
        JOptionPane.showMessageDialog(null, productList.toString(), "Product List", JOptionPane.INFORMATION_MESSAGE);
    }

    // Process Pending Transactions
    private static void processPendingTransactions() {
        if (pendingTransactions.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No pending transactions to process.");
            return;
        }

        double totalAmount = 0;
        for (Transaction transaction : pendingTransactions) {
            totalAmount += transaction.getTotalPrice();
        }

        String paymentChoice = JOptionPane.showInputDialog(
                "Total Amount: ₱" + totalAmount +
                "\nChoose payment method: 'credit' or 'other'");

        for (Transaction transaction : pendingTransactions) {
            String customerName = transaction.getCustomerName();
            if (!customerCredits.containsKey(customerName)) {
                JOptionPane.showMessageDialog(null, "Customer " + customerName + " not found. Skipping transaction.");
                continue;
            }

            if (paymentChoice != null && paymentChoice.equalsIgnoreCase("credit")) {
                processCreditPayment(customerName, transaction);
            } else if (paymentChoice != null && paymentChoice.equalsIgnoreCase("other")) {
                finalizeTransaction(transaction);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid payment choice. Transaction canceled.");
            }
        }

        generateReceipt();
        pendingTransactions.clear();
        JOptionPane.showMessageDialog(null, "All transactions processed.");
    }

    // Process Credit Payment
    private static void processCreditPayment(String customerName, Transaction transaction) {
        double customerCredit = customerCredits.get(customerName);
        if (customerCredit >= transaction.getTotalPrice()) {
            customerCredits.put(customerName, customerCredit - transaction.getTotalPrice());
            finalizeTransaction(transaction);
            JOptionPane.showMessageDialog(null, "Payment successful using credit.\nRemaining credit for "
                                          + customerName + ": ₱" + customerCredits.get(customerName));
        } else {
            JOptionPane.showMessageDialog(null, "Insufficient credit. Transaction canceled.");
        }
    }

    // Finalize Transaction
    private static void finalizeTransaction(Transaction transaction) {
        transaction.setStatus("Completed");
        transactions.add(transaction);
        JOptionPane.showMessageDialog(null, "Transaction for " + transaction.getItemName() + " completed successfully!");
    }

    // Generate a detailed receipt for all processed transactions
    private static void generateReceipt() {
        StringBuilder receipt = new StringBuilder();

        receipt.append("===== STORE RECEIPT =====\n")
               .append("Store Name: Example Store\n")
               .append("===================================\n");

        String customerName = transactions.isEmpty() ? "Unknown Customer" : transactions.get(0).getCustomerName();
        receipt.append("Customer: ").append(customerName).append("\n")
               .append("===================================\n");

        double totalPrice = 0;
        for (Transaction transaction : transactions) {
            receipt.append("Item: ").append(transaction.getItemName()).append("\n")
                   .append("Quantity: ").append(transaction.getQuantity()).append("\n")
                   .append("Unit Price: ₱").append(transaction.getTotalPrice() / transaction.getQuantity()).append("\n")
                   .append("Total: ₱").append(transaction.getTotalPrice()).append("\n")
                   .append("Status: ").append(transaction.getStatus()).append("\n")
                   .append("-----------------------------------\n");

            totalPrice += transaction.getTotalPrice();
        }

        receipt.append("===================================\n")
               .append("TOTAL AMOUNT: ₱").append(totalPrice).append("\n")
               .append("===================================\n");

        receipt.append("Payment Method: Credit\n");
        receipt.append("===================================\n")
               .append("Thank you for shopping with us!\n")
               .append("===== END OF RECEIPT =====");

        JOptionPane.showMessageDialog(null, receipt.toString(), "Receipt", JOptionPane.INFORMATION_MESSAGE);
    }

    // Change Staff Password
    private static void changeStaffPassword() {
        String currentPassword = JOptionPane.showInputDialog("Enter current password:");
        if (currentPassword != null && currentPassword.equals(loggedInUser.getPassword())) {
            String newPassword = JOptionPane.showInputDialog("Enter new password:");
            if (newPassword != null && !newPassword.trim().isEmpty()) {
                loggedInUser.setPassword(newPassword);
                JOptionPane.showMessageDialog(null, "Password changed successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "New password cannot be empty.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Incorrect current password.");
        }
    }

    // Customer Panel
    private static void customerPanel() {
        while (true) {
            String[] options = {"View Products", "Purchase Product", "View Profile", "Logout"};
            String choice = (String) JOptionPane.showInputDialog(
                    null,
                    "Customer Panel - Choose an option:",
                    "Customer Panel",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == null || choice.equals("Logout")) break;

            switch (choice) {
                case "View Products" -> viewProducts();
                case "Purchase Product" -> purchaseProduct();
                case "View Profile" -> viewCustomerProfile();
            }
        }
    }

    // View Customer Profile - Displays remaining credit
    private static void viewCustomerProfile() {
        // Get the current customer's credit from the customerCredits map
        double remainingCredit = customerCredits.get(loggedInUser.getUsername());

        // Create a message displaying the remaining credit
        String profileInfo = "Username: " + loggedInUser.getUsername() +
                             "\nRole: " + loggedInUser.getRole() +
                             "\nRemaining Credit: ₱" + remainingCredit;

        // Display the profile information in a message dialog
        JOptionPane.showMessageDialog(null, profileInfo, "Your Profile", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method to allow customers to purchase products
    private static void purchaseProduct() {
        StringBuilder selectedProducts = new StringBuilder();
        double totalPrice = 0;

        while (true) {
            String productName = JOptionPane.showInputDialog("Enter product name (or 'done' to finish):");
            if (productName.equalsIgnoreCase("done")) break;

            InventoryItem item = getInventoryItem(productName);
            if (item != null) {
                int quantity = Integer.parseInt(JOptionPane.showInputDialog("Enter quantity:"));
                if (quantity > 0 && quantity <= item.getQuantity()) {
                    double productTotal = item.getPrice() * quantity;
                    totalPrice += productTotal;
                    selectedProducts.append(item.getName()).append(" x").append(quantity)
                            .append(" - ₱").append(productTotal).append("\n");

                    // Deduct the quantity from inventory
                    item.setQuantity(item.getQuantity() - quantity);

                } else {
                    JOptionPane.showMessageDialog(null, "Invalid quantity or insufficient stock!");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Product not found!");
            }
        }

        if (selectedProducts.length() > 0) {
            // Check if the customer has enough credit
            double customerCredit = customerCredits.get(loggedInUser.getUsername());
            if (customerCredit >= totalPrice) {
                // Deduct credit from customer
                customerCredits.put(loggedInUser.getUsername(), customerCredit - totalPrice);

                // Create a new transaction for the customer
                pendingTransactions.add(new Transaction(loggedInUser.getUsername(), selectedProducts.toString(), 1, totalPrice));

                JOptionPane.showMessageDialog(null, "Products added to pending transactions!\nTotal: ₱" + totalPrice);
            } else {
                JOptionPane.showMessageDialog(null, "Insufficient credit! You only have ₱" + customerCredit);
            }
        }
    }

    // Get inventory item by name
    private static InventoryItem getInventoryItem(String name) {
        for (InventoryItem item : inventory) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }
}

// Supporting Classes

class UserAccount {
    private String username;
    private String password;
    private String role;
    private double credit;

    public UserAccount(String username, String password, String role, double credit) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.credit = credit;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }

    @Override
    public String toString() {
        return "Username: " + username + ", Role: " + role + ", Credit: ₱" + credit;
    }
}

class InventoryItem {
    private String name;
    private int quantity;
    private double price;

    public InventoryItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (Price: ₱" + price + ", Quantity: " + quantity + ")";
    }
}

class Transaction {
    private String customerName;
    private String itemName;
    private int quantity;
    private double totalPrice;
    private String status = "Pending";

    public Transaction(String customerName, String itemName, int quantity, double totalPrice) {
        this.customerName = customerName;
        this.itemName = itemName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName + ", Item: " + itemName + ", Quantity: " + quantity +
                ", Total Price: ₱" + totalPrice + ", Status: " + status;
    }
}
