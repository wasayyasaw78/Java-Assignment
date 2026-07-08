import java.util.ArrayList;
import java.util.List;

public class ProductDataConverter {
    public static class Product {
        public String name;
        public double price;
        public int stock;
    }

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        Product laptop = new Product();
        laptop.name = "Laptop";
        laptop.price = 1200.0;
        laptop.stock = 15;

        Product mouse = new Product();
        mouse.name = "Mouse";
        mouse.price = 25.0;
        mouse.stock = 50;

        Product keyboard = new Product();
        keyboard.name = "Keyboard";
        keyboard.price = 75.0;
        keyboard.stock = 30;

        products.add(laptop);
        products.add(mouse);
        products.add(keyboard);

        System.out.println("JSON:");
        System.out.println(toJson(products));

        System.out.println("\nCSV:");
        System.out.println(toCsv(products));
    }

    public static String toJson(List<Product> products) {
        StringBuilder json = new StringBuilder();
        json.append("[");

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            json.append("{\"name\":\"").append(p.name)
                .append("\",\"price\":")
                .append(p.price)
                .append(",\"stock\":")
                .append(p.stock)
                .append("}");

            if (i < products.size() - 1) {
                json.append(",");
            }
        }

        json.append("]");
        return json.toString();
    }

    public static String toCsv(List<Product> products) {
        StringBuilder csv = new StringBuilder();
        csv.append("name,price,stock\n");

        for (Product p : products) {
            csv.append(p.name).append(",")
               .append(p.price).append(",")
               .append(p.stock).append("\n");
        }

        return csv.toString().trim();
    }
}
