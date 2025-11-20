package servers;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class ClintServer {

    private static InetAddress host;
    private static final int port = 1234;

    public static void main(String[] args) {

        try {
            host = InetAddress.getLocalHost();

        } catch (UnknownHostException unknownHostException) {
            System.out.println("ERROR CAUSED BY : " + unknownHostException.getMessage());
        }
       accessServer();

    }

    private static void accessServer() {
        Socket link  = new Socket();   //step 1

        try {
            link = new Socket(host, port);  //step 1
            Scanner input = new Scanner(link.getInputStream()); // step 2
            PrintWriter output = new PrintWriter(link.getOutputStream(),true); //step 2
            Scanner userEntry = new Scanner(System.in);
            String message , response;
            do {
                System.out.println("ENTER  MESSAGE : ");
                message = userEntry.nextLine();
                output.println(message);    // step 3
                response = input.nextLine();  // step 3
                System.out.println("\nSERVER -->  "+response);

            }while(!message.equals("*****CLOSE****"));
            System.out.println("\n CLOSING CONNECTION " );
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("ERROR CAUSED BY : " + e.getMessage());
        }
        finally {
            try{
                System.out.println("\n CLOSING CONNECTION " );
                link.close();  // step 4
            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("\n UNABLE TO CLOSE CONNECTION DUE TO ERROR  :  " + e.getMessage());
                System.exit(1);
            }
        }
    }
}
