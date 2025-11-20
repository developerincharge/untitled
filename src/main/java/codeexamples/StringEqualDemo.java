package codeexamples;

public class StringEqualDemo {

    public static void main(String[] args) {

        String str1 = "Hello";
        String str2 = "Hello";

        System.out.println(str1 == str2);
        System.out.println(str1.equals(str2));
        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str1.compareTo(str2));
        System.out.println(str1.compareToIgnoreCase(str2));



        String str3 = new String("Hello");
        String str4 = new String("Hello");

        System.out.println(str3 == str4);
        System.out.println(str3.equals(str4));
        System.out.println(str3.equalsIgnoreCase(str4));
        System.out.println(str3.compareTo(str4));
        System.out.println(str3.compareToIgnoreCase(str4));


    }
}
