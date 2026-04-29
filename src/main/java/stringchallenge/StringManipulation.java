package stringchallenge;

public class StringManipulation {
    public static void main(String[] args) {
        String firstName = "Syed";
        String lastName = "Rizvi";
        String fullName = firstName.concat(" ").concat(lastName);
        System.out.println("Full Name : " + fullName.toUpperCase());
    }
}
