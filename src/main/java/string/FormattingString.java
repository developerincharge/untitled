package string;

public class FormattingString {
    public static void main(String[] args) {

       int marks = 45;
       String name = "Syed";

        String formatted = String.format("%s %s %s %d", "Hello", name, "your marks are", marks);
        System.out.println(formatted);
        System.out.printf("Hello %s your marks are %d%n", name, marks);
        System.out.printf("%s %s %s", "Hello", "World", "!");




    }
}
