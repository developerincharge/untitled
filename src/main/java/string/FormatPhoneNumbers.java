package string;

public class FormatPhoneNumbers {
    public static String formatPhoneNumber(long number) {
        // Convert the long number to a string
        String phoneNumber = Long.toString(number);

        // Check if the phone number has exactly 10 digits
        if (phoneNumber.length() != 10) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits long.");
        }

        // Format the phone number as XXX-XXX-XXXX
        return phoneNumber.substring(0, 3) + "-" + phoneNumber.substring(3, 6) + "-" + phoneNumber.substring(6);
    }

    public static void main(String[] args) {
        FormatPhoneNumbers Exercise = new FormatPhoneNumbers();
        // Test cases
        System.out.println(Exercise.formatPhoneNumber(1234567890L)); // Output: "123-456-7890"
        System.out.println(Exercise.formatPhoneNumber(5551234567L)); // Output: "555-123-4567"
        System.out.println(Exercise.formatPhoneNumber(9876543210L)); // Output: "987-654-3210"

        // Test invalid input
        try {
            System.out.println(Exercise.formatPhoneNumber(123456789L)); // Throws IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Output: "Phone number must be exactly 10 digits long."
        }
    }

}
