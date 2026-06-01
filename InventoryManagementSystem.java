import java.util.Scanner;

// =============================================================
//  INVENTORY MANAGEMENT SYSTEM — Separate Chaining Hash Table
// =============================================================

class Product {
    int productID;
    String name;
    int quantity;
    double price;
    String category;

    public Product(int productID, String name, int quantity, double price, String category) {
        this.productID = productID;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.category = category;
    }

    // Display All row — widths passed in from displayAll() after auto-fit scan
    public void displayRow(int rowNum, int chainNum, int nameW, int catW, int qtyW) {
        String numCell   = String.format("%-4d",  rowNum);
        String chainCell = String.format("%-5d",  chainNum);
        String idCell    = String.format("%-4d",  productID);
        String nameCell  = String.format("%-" + nameW + "s", name);
        String catCell   = String.format("%-" + catW  + "s", category);
        String qtyCell   = String.format("%-" + qtyW  + "s", String.format("%,d", quantity));
        String priceStr  = "PHP " + String.format("%,.2f", price);
        System.out.println("  | " + numCell + " | " + chainCell
                + " | " + idCell + " | " + nameCell
                + " | " + catCell + " | " + qtyCell
                + " | " + priceStr);
    }

    // Standalone mini-table used by Search / Modify result
    public void display() {
        String qtyStr   = String.format("%,d", quantity);
        String priceStr = "PHP " + String.format("%,.2f", price);
        System.out.println(
                "  +------+------------------------+----------------------+--------------+-----------------");
        System.out.println(
                "  | ID   | Name                   | Category             | Quantity     | Price");
        System.out.println(
                "  +------+------------------------+----------------------+--------------+-----------------");
        System.out.println(String.format("  | %-4d | %-22s | %-20s | %-12s | %s",
                productID, name, category, qtyStr, priceStr));
        System.out.println(
                "  +------+------------------------+----------------------+--------------+-----------------");
    }
}

// =============================================================
// CLASS: Node
// =============================================================
class Node {
    Product product;
    Node next;

    public Node(Product product) {
        this.product = product;
        this.next = null;
    }
}

// =============================================================
// CLASS: HashTable — custom Separate Chaining
// =============================================================
class HashTable {
    private Node[] inventorySlots;
    private int capacity;
    private int size = 0;

    public HashTable(int capacity) {
        this.capacity = capacity;
        this.inventorySlots = new Node[capacity];
    }

    public int hash(int productID) {
        return Math.abs(productID) % capacity;
    }

    public boolean insert(Product product) {
        int index = hash(product.productID);
        System.out.println("  \u2192 Hashed to slot: " + index);
        Node current = inventorySlots[index];
        while (current != null) {
            if (current.product.productID == product.productID
                    && current.product.name.equalsIgnoreCase(product.name))
                return false;
            current = current.next;
        }
        Node newNode = new Node(product);
        newNode.next = inventorySlots[index];
        inventorySlots[index] = newNode;
        size++;
        int chainLen = 0;
        Node probe = inventorySlots[index];
        while (probe != null) { chainLen++; probe = probe.next; }
        if (chainLen > 5)
            System.out.println(
                    "  Warning: chain at slot " + index + " has " + chainLen + " entries — resizing recommended.");
        return true;
    }

    // Check if a product with this ID + name already exists (no insert)
    public boolean exists(int productID, String name) {
        Node current = inventorySlots[hash(productID)];
        while (current != null) {
            if (current.product.productID == productID
                    && current.product.name.equalsIgnoreCase(name))
                return true;
            current = current.next;
        }
        return false;
    }

    public Product search(int productID, String name) {
        Node current = inventorySlots[hash(productID)];
        while (current != null) {
            if (current.product.productID == productID
                    && current.product.name.equalsIgnoreCase(name))
                return current.product;
            current = current.next;
        }
        return null;
    }

    public Node[] getByID(int productID) {
        int index = hash(productID);
        Node[] temp = new Node[capacity * 10];
        int count = 0;
        Node current = inventorySlots[index];
        while (current != null) {
            if (current.product.productID == productID)
                temp[count++] = current;
            current = current.next;
        }
        if (count == 0) return null;
        Node[] results = new Node[count];
        for (int i = 0; i < count; i++) results[i] = temp[i];
        return results;
    }

    public boolean delete(int productID, String name) {
        int index = hash(productID);
        Node current = inventorySlots[index];
        Node prev = null;
        while (current != null) {
            if (current.product.productID == productID
                    && current.product.name.equalsIgnoreCase(name)) {
                if (prev == null) inventorySlots[index] = current.next;
                else              prev.next = current.next;
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public boolean modifyProduct(int productID, String oldName,
            String newName, int newQty, double newPrice, String newCategory) {
        int index = hash(productID);
        if (!oldName.equalsIgnoreCase(newName)) {
            Node check = inventorySlots[index];
            while (check != null) {
                if (check.product.productID == productID
                        && check.product.name.equalsIgnoreCase(newName))
                    return false;
                check = check.next;
            }
        }
        Node current = inventorySlots[index];
        while (current != null) {
            if (current.product.productID == productID
                    && current.product.name.equalsIgnoreCase(oldName)) {
                current.product.name     = newName;
                current.product.quantity = newQty;
                current.product.price    = newPrice;
                current.product.category = newCategory;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Display All — auto-fit column widths to actual data
    public void displayAll() {
        double loadFactor = (double) size / capacity;
        System.out.println("\n  INVENTORY: ");
        System.out.printf("  Items: %d   |   Load Factor: %.2f%n", size, loadFactor);

        // --- First pass: find max width for Name, Category, Quantity ---
        int nameW = "Name".length();
        int catW  = "Category".length();
        int qtyW  = "Quantity".length();
        for (int i = 0; i < capacity; i++) {
            Node cur = inventorySlots[i];
            while (cur != null) {
                Product p = cur.product;
                nameW = Math.max(nameW, p.name.length());
                catW  = Math.max(catW,  p.category.length());
                qtyW  = Math.max(qtyW,  String.format("%,d", p.quantity).length());
                cur = cur.next;
            }
        }

        // --- Build separator and header dynamically ---
        String nameDash  = "-".repeat(nameW + 2);
        String catDash   = "-".repeat(catW  + 2);
        String qtyDash   = "-".repeat(qtyW  + 2);
        String sep = "  +------+-------+------+" + nameDash + "+" + catDash + "+" + qtyDash + "+-----------------";
        String hdr = "  | #    | Chain | ID   | "
                + String.format("%-" + nameW + "s", "Name") + " | "
                + String.format("%-" + catW  + "s", "Category") + " | "
                + String.format("%-" + qtyW  + "s", "Quantity") + " | Price";

        System.out.println(hdr);
        System.out.println(sep);

        // --- Second pass: print rows ---
        boolean anyProduct = false;
        int rowCount = 0;
        for (int i = 0; i < capacity; i++) {
            if (inventorySlots[i] != null) {
                anyProduct = true;
                Node current = inventorySlots[i];
                int chainPos = 1;
                while (current != null) {
                    rowCount++;
                    current.product.displayRow(rowCount, chainPos, nameW, catW, qtyW);
                    current = current.next;
                    chainPos++;
                }
            }
        }

        System.out.println(sep);
        if (!anyProduct)
            System.out.println("  Inventory is currently empty.");
    }

    public int getCapacity() { return capacity; }
}

// =============================================================
// CLASS: MainMenu
// =============================================================
class MainMenu {
    private HashTable hashTable;
    private Scanner scanner;

    public MainMenu() {
        hashTable = new HashTable(10);
        scanner   = new Scanner(System.in);
    }

    public void run() {
        System.out.println("   ==================================================");
        System.out.println("              INVENTORY MANAGEMENT SYSTEM");
        System.out.println("   ==================================================");
        int choice = -1;
        while (choice != 6) {
            printMenu();
            choice = readInt("  Enter your choice: ");
            switch (choice) {
                case 1: addProduct();           break;
                case 2: searchProduct();        break;
                case 3: deleteProduct();        break;
                case 4: modifyProduct();        break;
                case 5: hashTable.displayAll(); break;
                case 6:
                    System.out.println("\n  Are you sure you want to exit?");
                    System.out.println("    [1] Yes");
                    System.out.println("    [2] No");
                    if (readChoice(2) == 2) {
                        System.out.println("  Exit cancelled.");
                        choice = -1; // stay in loop
                    } else {
                        System.out.println("\n  Exiting system. Goodbye!");
                    }
                    break;
                default: System.out.println("  Invalid choice. Enter 1-6.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("  +------+----------------------------------------+");
        System.out.println("  |  No. |               MAIN MENU                |");
        System.out.println("  +------+----------------------------------------+");
        System.out.println("  |  [1] |  Add Product                           |");
        System.out.println("  |  [2] |  Search Product                        |");
        System.out.println("  |  [3] |  Delete Product                        |");
        System.out.println("  |  [4] |  Modify Product                        |");
        System.out.println("  |  [5] |  Display All Products                  |");
        System.out.println("  |  [6] |  Exit                                  |");
        System.out.println("  +------+----------------------------------------+");
    }

    // ----------------------------------------------------------
    // HELPER: printProductsUnderID
    //         Shows a formatted table (ID | Category | Name)
    //         for all products stored under the given product ID.
    // ----------------------------------------------------------
    private void printProductsUnderID(int productID, Node[] matches) {
        System.out.println("\n  Products under ID " + productID + ":");
        System.out.println("  +------+----------------------+------------------------+");
        System.out.println("  | ID   | Category             | Name                   |");
        System.out.println("  +------+----------------------+------------------------+");
        for (Node match : matches) {
            System.out.println(String.format("  | %-4d | %-20s | %-22s |",
                    match.product.productID,
                    match.product.category,
                    match.product.name));
        }
        System.out.println("  +------+----------------------+------------------------+");
    }

    // ----------------------------------------------------------
    // ADD PRODUCT
    // ----------------------------------------------------------
    private void addProduct() {
        System.out.println("\nAdd Product");

        String category = pickCategory();
        if (category == null) {
            System.out.println("  Cancelled.");
            return;
        }

        System.out.println("\n  1. Enter Product ID");
        System.out.println("  2. Cancel");
        if (readChoice(2) == 2) { System.out.println("  Cancelled."); return; }

        int productID;
        while (true) {
            System.out.println();
            System.out.print("  Product ID: ");
            try {
                productID = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("  Must be a whole number. Try again.");
            }
        }

        System.out.println("\n  1. Enter Product Name");
        System.out.println("  2. Cancel");
        if (readChoice(2) == 2) { System.out.println("  Cancelled."); return; }

        String name;
        while (true) {
            System.out.println();
            System.out.print("  Product Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("  Name cannot be empty. Try again.");
                continue;
            }
            if (hashTable.exists(productID, name)) {
                System.out.println("  !! '" + name + "' already exists under ID " + productID
                        + ". Enter a different name.");
                continue;
            }
            break;
        }

        System.out.println("\n  1. Enter Quantity");
        System.out.println("  2. Cancel");
        if (readChoice(2) == 2) { System.out.println("  Cancelled."); return; }

        int quantity;
        while (true) {
            System.out.println();
            System.out.print("  Quantity: ");
            try {
                quantity = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("  Must be a whole number. Try again.");
            }
        }

        System.out.println("\n  1. Enter Price");
        System.out.println("  2. Cancel");
        if (readChoice(2) == 2) { System.out.println("  Cancelled."); return; }

        double price;
        while (true) {
            System.out.println();
            System.out.print("  Price: ");
            try {
                price = Double.parseDouble(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("  Must be a number (e.g. 1300). Try again.");
            }
        }

        hashTable.insert(new Product(productID, name, quantity, price, category));
        System.out.println("\n  Product added. ID: " + productID);
    }

    // ----------------------------------------------------------
    // SEARCH PRODUCT
    // ----------------------------------------------------------
    private void searchProduct() {
        System.out.println("\nSearch Product");

        System.out.println("  1. Enter Product ID");
        System.out.println("  2. Cancel");
        if (readChoice(2) == 2) { System.out.println("  Cancelled."); return; }

        int productID;
        while (true) {
            System.out.println();
            System.out.print("  Product ID: ");
            try {
                productID = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("  Must be a whole number. Try again.");
            }
        }

        // Show table of all products under this ID before asking for name
        Node[] matches = hashTable.getByID(productID);
        if (matches == null) {
            System.out.println("  No products found with ID: " + productID);
            return;
        }
        printProductsUnderID(productID, matches);

        System.out.println("\n  1. Enter Product Name");
        System.out.println("  2. Cancel");
        if (readChoice(2) == 2) { System.out.println("  Cancelled."); return; }

        String name;
        while (true) {
            System.out.println();
            System.out.print("  Product Name: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) break;
            System.out.println("  Name cannot be empty. Try again.");
        }

        Product found = hashTable.search(productID, name);
        if (found != null) {
            System.out.println("\n  Product Found:");
            found.display();
        } else {
            System.out.println("\n  Product not found.");
        }
    }

    // ----------------------------------------------------------
    // DELETE PRODUCT
    // ----------------------------------------------------------
    private void deleteProduct() {
        System.out.println("\nDelete Product");

        System.out.println("  1. Enter Product ID");
        System.out.println("  2. Cancel");
        if (readChoice(2) == 2) { System.out.println("  Cancelled."); return; }

        int productID;
        while (true) {
            System.out.println();
            System.out.print("  Product ID: ");
            try {
                productID = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("  Must be a whole number. Try again.");
            }
        }

        Node[] matches = hashTable.getByID(productID);
        if (matches == null) {
            System.out.println("  No products found with ID: " + productID);
            return;
        }

        // Show table then numbered pick list
        printProductsUnderID(productID, matches);
        System.out.println();
        for (int i = 0; i < matches.length; i++)
            System.out.println("    [" + (i + 1) + "] " + matches[i].product.name);
        System.out.println("    [0] Cancel");

        int pick;
        while (true) {
            System.out.println();
            pick = readInt("  Enter number to delete: ");
            if (pick == 0) { System.out.println("  Cancelled."); return; }
            if (pick >= 1 && pick <= matches.length) break;
            System.out.println("  Enter a number between 0 and " + matches.length + ".");
        }

        String nameToDelete = matches[pick - 1].product.name;

        System.out.println("\n  Are you sure you want to delete '" + nameToDelete + "'?");
        System.out.println("    [1] Yes");
        System.out.println("    [2] No");
        if (readChoice(2) == 2) {
            System.out.println("  Deletion cancelled.");
            return;
        }

        if (hashTable.delete(productID, nameToDelete))
            System.out.println("\n  '" + nameToDelete + "' removed from inventory.");
        else
            System.out.println("\n  Failed to delete product.");
    }

    // ----------------------------------------------------------
    // MODIFY PRODUCT — single field selector (pick what to change)
    // ----------------------------------------------------------
    private void modifyProduct() {
        System.out.println("\nModify Product");

        System.out.println("  1. Enter Product ID");
        System.out.println("  2. Cancel");
        if (readChoice(2) == 2) { System.out.println("  Cancelled."); return; }

        int productID;
        while (true) {
            System.out.println();
            System.out.print("  Product ID: ");
            try {
                productID = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("  Must be a whole number. Try again.");
            }
        }

        Node[] matches = hashTable.getByID(productID);
        if (matches == null) {
            System.out.println("  No products found with ID: " + productID);
            return;
        }

        // Show table then numbered pick list
        printProductsUnderID(productID, matches);
        System.out.println();
        for (int i = 0; i < matches.length; i++)
            System.out.println("    [" + (i + 1) + "] " + matches[i].product.name);
        System.out.println("    [0] Cancel");

        int pick;
        while (true) {
            System.out.println();
            pick = readInt("  Enter number to modify: ");
            if (pick == 0) { System.out.println("  Cancelled."); return; }
            if (pick >= 1 && pick <= matches.length) break;
            System.out.println("  Enter a number between 0 and " + matches.length + ".");
        }

        Product target = matches[pick - 1].product;
        System.out.println("\n  Editing: " + target.name + " (ID: " + target.productID + ")");

        String newName     = target.name;
        int    newQty      = target.quantity;
        double newPrice    = target.price;
        String newCategory = target.category;

        while (true) {
            System.out.println("\n  What would you like to change?");
            System.out.println("    1. Name      [current: " + newName + "]");
            System.out.println("    2. Quantity  [current: " + String.format("%,d", newQty) + "]");
            System.out.printf( "    3. Price     [current: PHP %,.2f]%n", newPrice);
            System.out.println("    4. Category  [current: " + newCategory + "]");
            System.out.println("    5. Save & Exit");
            System.out.println("    6. Cancel");

            int field = readChoice(6);

            if (field == 6) { System.out.println("  Modification cancelled."); return; }
            if (field == 5) break;

            if (field == 1) {
                while (true) {
                    System.out.println();
                    System.out.print("  New Name: ");
                    String input = scanner.nextLine().trim();
                    if (!input.isEmpty()) { newName = input; break; }
                    System.out.println("  Name cannot be empty. Try again.");
                }
            } else if (field == 2) {
                while (true) {
                    System.out.println();
                    System.out.print("  New Quantity: ");
                    try { newQty = Integer.parseInt(scanner.nextLine().trim()); break; }
                    catch (NumberFormatException e) {
                        System.out.println("  Must be a whole number. Try again.");
                    }
                }
            } else if (field == 3) {
                while (true) {
                    System.out.println();
                    System.out.print("  New Price: ");
                    try { newPrice = Double.parseDouble(scanner.nextLine().trim()); break; }
                    catch (NumberFormatException e) {
                        System.out.println("  Must be a number (e.g. 1300). Try again.");
                    }
                }
            } else if (field == 4) {
                String picked = pickCategory();
                if (picked != null) newCategory = picked;
            }
        }

        boolean result = hashTable.modifyProduct(productID, target.name, newName, newQty, newPrice, newCategory);
        if (result) {
            System.out.println("\n  Product updated successfully.");
            Product updated = hashTable.search(productID, newName);
            if (updated != null) updated.display();
        } else {
            System.out.println("\n  A product with that name already exists under ID " + productID + ".");
        }
    }

    // ----------------------------------------------------------
    // HELPER: pickCategory
    // ----------------------------------------------------------
    private String pickCategory() {
        String[] presets = {
                "Electronics",
                "Food & Beverage",
                "Clothing & Apparel",
                "Health & Beauty",
                "Office Supplies",
                "Tools & Hardware",
                "Toys & Games",
                "Furniture"
        };
        while (true) {
            System.out.println("\n  Select a Category:");
            for (int i = 0; i < presets.length; i++)
                System.out.println("    [" + (i + 1) + "] " + presets[i]);
            System.out.println("    [9] Other / Add my own category");
            System.out.println("    [0] Cancel");
            System.out.print("  Choice: ");
            String raw = scanner.nextLine().trim();
            int choice;
            try { choice = Integer.parseInt(raw); }
            catch (NumberFormatException e) {
                System.out.println("  Invalid input. Please enter a number.");
                continue;
            }
            if (choice == 0) return null;
            if (choice >= 1 && choice <= presets.length) return presets[choice - 1];
            if (choice == 9) {
                while (true) {
                    System.out.print("  Enter custom category (or type 'cancel' to go back): ");
                    String custom = scanner.nextLine().trim();
                    if (custom.equalsIgnoreCase("cancel")) break;
                    if (!custom.isEmpty()) return custom;
                    System.out.println("  Category cannot be empty. Try again.");
                }
            } else {
                System.out.println("  Invalid choice. Please select from the menu.");
            }
        }
    }

    // ----------------------------------------------------------
    // HELPER: readChoice — loops until 1..max is entered
    // ----------------------------------------------------------
    private int readChoice(int max) {
        while (true) {
            System.out.print("  Choice: ");
            String input = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(input);
                if (val >= 1 && val <= max) return val;
                System.out.println("  Enter a number between 1 and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input. Enter a number between 1 and " + max + ".");
            }
        }
    }

    // ----------------------------------------------------------
    // HELPER: readInt — loops until any valid integer is entered
    // ----------------------------------------------------------
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try { return Integer.parseInt(input); }
            catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }
}

// =============================================================
// Entry point
// =============================================================
public class InventoryManagementSystem {
    public static void main(String[] args) {
        new MainMenu().run();
    }
}
