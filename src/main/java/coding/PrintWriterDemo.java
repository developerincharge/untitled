package coding;

import java.io.PrintWriter;

public class PrintWriterDemo {

    public static void main(String[] args) {

        PrintWriter pw = new PrintWriter(System.out,true);
        String st = "Syed Rizvi";
        pw.println("This is "+st);
    }
}
