package servers;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;


public class ServerClientMain {

    private static ServerSocket serverSocket;
    private static final int PORT = 1234;

    public static void main(String[] args) throws IOException {
        System.out.println("OPENING SERVER ON PORT " + PORT + "\n");

        try {
            serverSocket = new ServerSocket(PORT);  // Step 1
        } catch (IOException ioException) {
            System.out.println("SERVER UNABLE TO ATTACH TO PORT ! EXCEPTION" + ioException.getMessage());
            System.exit(1);
        }
        do {
            handleClient();
        }while(true);

    }
   private static void handleClient() throws IOException {
        Socket link = null;     // Step 2
        try {
            link = serverSocket.accept();  //  // Step 2

            Scanner input = new Scanner(link.getInputStream());
            PrintWriter output = new PrintWriter(link.getOutputStream(), true);

            int numMessages = 0;
            String message = input.nextLine();
            while (!message.equals("exit")) {
                System.out.println("MESSAGE RECEIVED  : --> " + message);
                numMessages++;
                output.println("MESSAGE NUM  "+numMessages + " : "+message);  // Step 4
                message = input.nextLine();
            }
            output.println(numMessages + " MESSAGES RECEIVED   "+message);  // Step 4
        } catch (IOException ioException) {

        }finally {
            try {
                System.out.println("\n ****CLOSING CONNECTION****");
            } catch (Exception e) {
                System.out.println("UNABLE TO DISCONNECT!  EXCEPTION: " + e.getMessage());
                System.exit(1);
            }
        }
     }
   }


