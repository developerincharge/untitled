package codeexamples;

public class AnagramChecker1 {

    public static boolean areAnagrams(String str1, String str2){

        if(str1.length() != str2.length()){
            return false;
        }
         String sortedStr1 = str1
                 .toLowerCase()
                 .chars()
                 .sorted()
                 .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                 .toString();

         String sortedStr2 = str2
                 .toLowerCase()
                 .chars()
                 .sorted()
                 .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                 .toString();

           return sortedStr1.equals(sortedStr2);

    }


    public static void main(String[] args) {

          String str1 = "Listen";
          String str2 = "Silent";


          boolean result = areAnagrams(str1, str2);
//
          if(result){
              System.out.println("Str1 and Str2 are anagrams   :"+result);
             // System.out.println("String \"" + str1 + "\" and \"" + str2 + "\" anagrams? " + result);
          }else{
              System.out.println("Str1 and Str2 are not anagrams  :"+result);
              //System.out.println("String \"" + str1 + "\" and \"" + str2 + "\" are not anagrams? " + result);
          }
    }
}
