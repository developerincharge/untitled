package servers;


import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class UDPClientDemo {

    private static InetAddress host;
    private static final int PORT= 2082;
    private static DatagramSocket datagramSocket;
    private static DatagramPacket inPacket, outPacket;
    private static byte[] buffer;


    public static void main(String[] args) {

        try {
            host = InetAddress.getLocalHost();
        } catch (UnknownHostException e) {
            System.out.println("ERROR  : "+e.getMessage());
            System.exit(1);
        }
        accessServer();
    }

    private static void accessServer(){

        try {
            datagramSocket = new DatagramSocket();  //step 1
            Scanner userEntry = new Scanner(System.in);

            String message = "", response = "";    // step 2

            do {
                System.out.println("Enter message to send to server:     \n");
                 message = userEntry.nextLine();
                 if (message.equals("****CLOSE****")) {
                     outPacket = new DatagramPacket(message.getBytes(), message.length(), host, PORT);
                     datagramSocket.send(outPacket);  //step 3
                     buffer = new byte[256];    //  step 4
                     inPacket = new DatagramPacket(buffer, buffer.length); //step 5
                     datagramSocket.receive(inPacket); //step 6
                     response = new String(inPacket.getData(), 0, inPacket.getLength()); //step 7
                     System.out.println("\n Response from server:  "+response);
                     System.out.println("Message   : "+message);
                 }
            }while(!message.equals("****CLOSE****"));

        } catch (SocketException e) {
            System.out.println("ERROR  : "+e.getMessage());
        } catch (IOException e) {
            System.out.println("ERROR  : "+e.getMessage());
            e.printStackTrace();
        }
        finally {
            System.out.println("\n Closing client Connection .....*" );
            datagramSocket.close();
        }
    }
}
