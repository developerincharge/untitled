package coding;

import java.io.BufferedReader;
import java.io.IOException;

public class StringOverload {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new java.io.InputStreamReader(System.in));

        String x,y;

        System.out.println("Enter First Value :\n");
        x = br.readLine();
        System.out.println("Enter Second Value :\n");
        y = br.readLine();

        OverLoading overLoading = new OverLoading();
        
        int num1 = Integer.parseInt(x);
        int num2 = Integer.parseInt(y);
        
        System.out.println(overLoading.add(num1, num2));
        
        

    }
}

class OverLoading{

    String add(String a, String b) {
       // return a +" "+b;
    	return a + b;
    }
    int add(int a, int b) {
        return a + b;
    }
    

}
