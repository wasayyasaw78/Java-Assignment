public class CardValidator {

    public static boolean isValidLuhn(String cardNumber) {
        // Remove any potential spaces or dashes
        cardNumber = cardNumber.replaceAll("\\s+", "");
        
        int sum = 0;
        boolean shouldDouble = false;

        // Loop through the string from right to left
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            // Convert character to integer
            int digit = cardNumber.charAt(i) - '0';

            // Validate that the character is a digit
            if (digit < 0 || digit > 9) {
                return false; 
            }

            if (shouldDouble) {
                digit *= 2;
                // If doubling results in a two-digit number, add the digits together
                // (e.g., 16 -> 1 + 6 = 7, which is mathematically equal to 16 - 9)
                if (digit > 9) {
                    digit -= 9;
                }
            }

            sum += digit;
            // Alternate the flag for every second digit
            shouldDouble = !shouldDouble;
        }

        // Valid if the total sum ends in zero
        return (sum % 10 == 0);
    }

    public static void main(String[] args) {
        // Test with the card number from the image
        String testCard = "4137 8947 1175 5904";
        System.out.println("Is valid: " + isValidLuhn(testCard)); // Outputs: true
    }
}
