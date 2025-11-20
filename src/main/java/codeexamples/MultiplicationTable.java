package codeexamples;

import java.io.*;

public class MultiplicationTable {
    
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a number: ");
        int N = Integer.parseInt(bufferedReader.readLine().trim());
        
        System.out.println("Multiplication Table for " + N + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d%n", N, i, N * i);
        }

        bufferedReader.close();
    }
}