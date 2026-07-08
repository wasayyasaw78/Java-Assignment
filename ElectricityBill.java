import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter the total number of units consumed: ");
        double units = scanner.nextDouble();

        double totalBill = 0.0;

        // Progressive slab calculation logic
        if (units > 0) {
            if (units <= 100) {
                totalBill = units * 15;
            } else if (units <= 300) {
                totalBill = (100 * 15) + ((units - 100) * 25);
            } else if (units <= 500) {
                totalBill = (100 * 15) + (200 * 25) + ((units - 300) * 35);
            } else {
                totalBill = (100 * 15) + (200 * 25) + (200 * 35) + ((units - 500) * 50);
            }

            System.out.println("Total Electricity Bill: " + totalBill + " PKR");
        } else {
            System.out.println("Invalid input! Units must be greater than 0.");
        }

        scanner.close();
    }
}
