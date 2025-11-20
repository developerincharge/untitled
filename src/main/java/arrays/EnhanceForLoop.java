package arrays;

public class EnhanceForLoop {

    public static void main(String[] args) {


        String names[] = { "Java", "Python", "JavaScript", "C++", "Ruby" };
   // Traditional for loop
        for(int i= 0; i < names.length; i++) {
            System.out.println(names[i]);
        }



        System.out.println("#################");
        // Enhanced for Each loop
        for (String name : names) {
            System.out.println(name);
        }
    }
}
