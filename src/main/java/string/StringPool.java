package string;

public class StringPool {
    public static void main(String[] args) {
        // This will be put in the string constant pool in the (Heap memory) area
        String string1  = "Java";
        // This will be found in the Pool, so it will point to reuse the reference of string1
        String string2 =  "Java";
        // This will create a new Object in the heap/jvm memory area
        String string3 = new String("Java");//  new keyword is used, it will create a new object

        //  ==    here you are comparing the reference of the object
        System.out.println(string1 == string2); // true
        System.out.println(string1 == string3); // false that why it is false, it's new location and a new object
        // equals()   So both statement will show true because they have same contents
        System.out.println(string1.equals(string2)); // true
        System.out.println(string1.equals(string3)); // true


    }
}
