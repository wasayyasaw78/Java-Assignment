import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class AverageFromCsv {
    public static void main(String[] args) {
        String fileName = "products.csv";
        double totalPrice = 0.0;
        int productCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");
                if (data.length >= 2) {
                    try {
                        double price = Double.parseDouble(data[1].trim());
                        totalPrice += price;
                        productCount++;
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid row: " + line);
                    }
                }
            }

            if (productCount > 0) {
                double averagePrice = totalPrice / productCount;
                System.out.printf("Average Price: %.2f PKR%n", averagePrice);
                System.out.println("Number of Products: " + productCount);
            } else {
                System.out.println("No valid product data found.");
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
