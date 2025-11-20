package string;

public class StringImmutability {
    public static void main(String[] args) {

        String str1 = "Hello";
        System.out.println("str1 address value : "+System.identityHashCode(str1));
        System.out.println("str1 string value  : "+ str1);
        String str2 = str1.concat(" World");
        System.out.println("str2 address value  : "+System.identityHashCode(str2));
        System.out.println("str2   Hello World  :" + str2);

        String str3 = "World";
        System.out.println("str3 address value  : "+System.identityHashCode(str3));
        System.out.println("str3 string  value  : "+str3);
        String str4 = str1.concat(str2);
        System.out.println("str4 address value  : "+System.identityHashCode(str4));
        System.out.println("str4  String value  : "+str4);
        String str5 = str1 + str2;
        System.out.println("str5 address value  : "+System.identityHashCode(str5));
        System.out.println("str5 string value  : "+str5);
        String str6 = "Hello";
        System.out.println("str6 address value  : "+System.identityHashCode(str6));
        System.out.println("str6 string value  : "+str6);
        System.out.println("str1 value before modifying string : "+System.identityHashCode(str1));
        str1 = str1.toUpperCase();
        System.out.println("str1 value after modifying string : "+System.identityHashCode(str1));


    }
}
