package string;

public class StringComparison {
    public static void main(String[] args) {

        String string1 = "Hello, World!";
        String string2 = "Hello, World!";
        String string3 = "HELLO, WORLD!";

        // using ==
        System.out.println(string1 == string2); // true
        System.out.println(string1 == string3); // false

        // using equals()
        System.out.println(string1.equals(string2)); // true
        System.out.println(string1.equals(string3)); // false

        // using equalsIgnoreCase()
        System.out.println(string1.equalsIgnoreCase(string3)); // true

        // using compareTo  using lexicographical  order
        System.out.println(string1.compareTo(string2)); // 0 means both are same and equal
        System.out.println(string1.compareTo(string3)); // -32 means string1 is less than string3
        System.out.println(string3.compareTo(string1)); // 32 means string3 is greater than

        // using compareToIgnoreCase
        System.out.println(string1.compareToIgnoreCase(string3)); // 0 means both are same and equal

        // using startsWith()

        System.out.println(string1.startsWith("Hello")); // true
        System.out.println(string1.startsWith("hello")); // false

        // using endsWith()

        System.out.println(string1.endsWith("!")); // true
        System.out.println(string1.endsWith("world!")); // false

        // using contains()

        System.out.println(string1.contains("Hello")); // true
        System.out.println(string1.contains("hello")); // false

        // using indexOf()

        System.out.println(string1.indexOf("Hello")); // 0
        System.out.println(string1.indexOf("hello")); // -1

        // using lastIndexOf()

        System.out.println(string1.lastIndexOf("Hello")); // 0
        System.out.println(string1.lastIndexOf("hello")); // -1

        // using length()

        System.out.println(string1.length()); // 13

        // using charAt()

        System.out.println(string1.charAt(0)); // H


        String str1 = new String("Hello");
        String str2 = new String("Hello");
        System.out.println(str1 == str2);// false
        System.out.println(str1.equals(str2)); // true   // mostly used
        System.out.println(str1.equalsIgnoreCase(str2)); // true   // mostly used
    }
}
