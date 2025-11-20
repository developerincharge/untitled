package exceptions;

public class FinallyBlockInException {

    public static void main(String[] args) {

        int []a = new int[5];

        System.out.println("Hello Java");

        try{
            System.out.println(a[8]);
        }catch( Exception e){
            System.out.println("Exception Handled");
        } finally {
            System.out.println("This code will Run always");
        }



    }
}
