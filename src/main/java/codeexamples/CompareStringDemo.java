package codeexamples;

public class CompareStringDemo {

    public static void main(String[] args) {


        String str1 = "Sandeep";
        String str2 = "Sandeep";

        boolean isCompare = false;

        for(int i =0; i < str1.length(); i++){

            if(str1.charAt(i) != str2.charAt(i)){
                isCompare = false;
                break;
            }
            isCompare = true;
        }
        System.out.println(" Is Both the string are equal "+isCompare);

        System.out.println(str1.compareTo(str2));
    }
}
