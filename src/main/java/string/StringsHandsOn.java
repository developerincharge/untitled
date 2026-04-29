package string;

public class StringsHandsOn {
    public static void main(String[] args) {

        // Declaration:
        String string ;

        // Initialization:

        string = "Hello, World!";

        String greeting = "Hello, World!";

        //String name = getName();

        String name = new String("Anuj");
        System.out.println(name);

        System.out.println(getName());

        // Declare multiple string variables and initialize separately

        String firstName, lastName;
        firstName = "John";
        lastName = "Doe";

        System.out.println("First Name: " + firstName);
        String newName = new String ("John");
        System.out.println("Change firstName :  "+newName);
        System.out.println("Last Name: " + lastName);
       // if(firstName == newName){ // compare the reference of both string
       if(firstName.equals(newName)){ // compare the content of both string
            System.out.println("Both firstName are  same");
        }else{
            System.out.println("Both firstName not at the same location");
        }

        // Use String Constructor with empty constructor

        String str = new String("Hello, Java");
        System.out.println(str);
        // Use String Constructor with empty value
        String emptyStr = new String();
        System.out.println("/'emptyStr'/ no value"+emptyStr);

        // Use String Constructor with a character array
        String str1 = new String(new char[]{'H', 'e', 'l', 'l', 'o', ',', 'W', 'o', 'r', 'l', 'd'});
        System.out.println(str1);

        // Use String Constructor to combined two character array
        char[] charArray1 = {'H', 'e', 'l', 'l', 'o'};
        char[] charArray2 = {'W', 'o', 'r', 'l', 'd'};
        String combined  = new String(charArray1) +","+new String(charArray2);
        System.out.println(combined);

        // String object with portion of array, offset and length
        // value array ->  Array that is the source of characters
        // offset ->  The initial offset
        // length or count->  The length
        // 0 1 2 3 4
        // w o r l d
        String strFromCharArray = new String(charArray2, 2, 3);
        System.out.println(strFromCharArray);

        // Converting String from ASCII Values

        byte[] ascii = {65,66,67,68,69,70,71,73,74,75,76,77,78,79,80,81,82,83,84,85,86,87,88,89,90,44,45,46,47,48,49,50,51,52,53,54,55,56,57,58,59,60,61,62,63,64,91,92,93,94,95,96,97,98,99,100,101,102,103,104,105,106,107,108,109,110,111,112,113,114,115,116,117,118,119,120,121,122,123,123,124,125,126,127, (byte)165, (byte)178};
        String convertedFromAscii = new String(ascii);
        System.out.println(convertedFromAscii);

        // Creating String fro ASCII Values

        String strFromAscii = new String(new byte[]{(byte) 72, (byte) 101, (byte) 108, (byte) 108, (byte) 111, (byte)44, (byte)165, (byte) 178, (byte) 97, (byte) 108, (byte) 111, (byte) 101 });
        System.out.println(strFromAscii);








    }

    private static String getFirstName() {
        return "John";
    }

    private static String getName() {
        return "Hi";
    }

}
