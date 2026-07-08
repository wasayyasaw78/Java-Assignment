import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class InventoryManager {
    // HashMap to store product name as key and quantity as value
    private static HashMap<String, Integer> inventory = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Populating initial stock as per the example
        inventory.put("Apples", 50);
        inventory.put("Bananas", 30);
        inventory.put("Oranges", 40);

        while (true) {
            System.out.println("\n--- Inventory Manager ---");
            System.out.println("1. Add Stock");
            System.out.println("2. Remove Stock");
            System.out.println("3. Check Stock Level");
            System.out.println("4. Display All Products");
            System.out.println("5. Exit");
            System.out.print("Select an operation (1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            switch (choice) {
                case 1:
                    addStock();
                    break;
                case 2:
                    removeStock();
                    break;
                case 3:
                    checkStock();
                    break;
                case 4:
                    displayInventory();
                    break;
                case 5:
                    System.out.println("Exiting Inventory Manager. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Please select between 1 and 5.");
            }
        }
    }

    // 1. Function to add stock
    public static void addStock() {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter quantity to add: ");
        int quantity = scanner.nextInt();

        if (quantity < 0) {
            System.out.println("Quantity cannot be negative!");
            return;
        }

        // getOrDefault handles both existing items and brand new items
        int currentStock = inventory.getOrDefault(name, 0);
        inventory.put(name, currentStock + quantity);
        System.out.println("Successfully added " + quantity + " to " + name + ".");
    }

    // 2. Function to remove stock
    public static void removeStock() {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine().trim();

        if (!inventory.containsKey(name)) {
            System.out.println("Product '" + name + "' does not exist in inventory.");
            return;
        }

        System.out.print("Enter quantity to remove: ");
        int quantity = scanner.nextInt();

        if (quantity < 0) {
            System.out.println("Quantity cannot be negative!");
            return;
        }

        int currentStock = inventory.get(name);
        if (quantity > currentStock) {
            System.out.println("Error: Not enough stock! Current stock of " + name + " is " + currentStock + ".");
        } else {
            inventory.put(name, currentStock - quantity);
            System.out.println("Successfully removed " + quantity + " from " + name + ".");
        }
    }

    // 3. Function to check stock level for a specific product
    public static void checkStock() {
        System.out.print("Enter product name to check: ");
        String name = scanner.nextLine().trim();

        if (inventory.containsKey(name)) {
            System.out.println("Stock level for '" + name + "': " + inventory.get(name));
        } else {
            System.out.println("Product '" + name + "' is not in the inventory.");
        }
    }

    // 4. Function to display all products
    public static void displayInventory() {
        if (inventory.isEmpty()) {
            System.out.println("The inventory is currently empty.");
            return;
        }

        System.out.println("\n--- Current Stock List ---");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
