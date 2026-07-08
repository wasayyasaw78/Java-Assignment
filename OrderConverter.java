import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import java.util.Arrays;
import java.util.List;

public class OrderConverter {

    public static class Customer {
        public String name;
        public String email;

        public Customer(String name, String email) {
            this.name = name;
            this.email = email;
        }
    }

    public static class Item {
        public String product;
        public int quantity;
        public int price;

        public Item(String product, int quantity, int price) {
            this.product = product;
            this.quantity = quantity;
            this.price = price;
        }
    }

    public static class Order {
        public String order_id;
        public Customer customer;
        public String order_date;
        public List<Item> items;
        public String shipping_address;
        public int total_amount;
        public String payment_method;
        public String order_status;

        public Order(String order_id, Customer customer, String order_date, List<Item> items, 
                     String shipping_address, int total_amount, String payment_method, String order_status) {
            this.order_id = order_id;
            this.customer = customer;
            this.order_date = order_date;
            this.items = items;
            this.shipping_address = shipping_address;
            this.total_amount = total_amount;
            this.payment_method = payment_method;
            this.order_status = order_status;
        }
    }

    public static void main(String[] args) {
        try {
            // Data initialize karna
            Customer customer = new Customer("Alice Johnson", "alice@email.com");
            Item item1 = new Item("Laptop", 2, 1200);
            Item item2 = new Item("Mouse", 1, 25);
            List<Item> orderItems = Arrays.asList(item1, item2);

            Order order = new Order("#1001", customer, "2024-01-15", orderItems, 
                                    "123 Main St, New York, NY 10001", 2425, "Credit Card", "Shipped");
            List<Order> orders = Arrays.asList(order);

            // 1. JSON Output
            ObjectMapper jsonMapper = new ObjectMapper();
            String jsonOutput = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(orders);
            System.out.println("--- JSON Output ---");
            System.out.println(jsonOutput);

            // 2. YML Output
            YAMLMapper yamlMapper = new YAMLMapper();
            String yamlOutput = yamlMapper.writeValueAsString(orders);
            System.out.println("\n--- YML Output ---");
            System.out.println(yamlOutput);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
