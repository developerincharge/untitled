package servers;


import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class ClientDatagramDemo {

    private static InetAddress host;

    private static final int PORT = 2082;

    private static DatagramSocket datagramSocket;

    private static DatagramPacket inPacket,  outPacket;

    private static byte[]  buffer;


    public static void main(String[] args) {


        try {

            host = InetAddress.getByName("localhost");
        }
        catch (UnknownHostException unknownHostException) {
            System.out.println("ERROR  :  "+unknownHostException.getMessage());
            System.exit(1);

        }
        accessServer();
    }
    public static void accessServer() {
       try{
           datagramSocket = new DatagramSocket();    //STEP 1
           Scanner userEntry = new Scanner(System.in);
           String  message = "", response="";
           do{
               System.out.println("Enter a message to send to the server:  " );
               message = userEntry.nextLine();
               if(!message.equals("***bye=close***")){
                   outPacket = new  DatagramPacket(message.getBytes(), message.length(), host, PORT); //STEP 2
                   datagramSocket.send(outPacket); //STEP 3
                   buffer = new byte[256]; //STEP 4
                   inPacket = new DatagramPacket(buffer, buffer.length);
                   datagramSocket.receive(inPacket); //STEP 5
                   response = new String(inPacket.getData(), 0, inPacket.getLength()); //step 6
                   System.out.println("\n SERVER RESPONSE   :  > "+response);
               }
           }while(!message.equals("***bye=close***"));
       }catch (IOException ioException){
           ioException.printStackTrace();
           System.out.println("ERROR  :  "+ioException.getMessage());
       }
       finally {
           System.out.println("\nClosing the client connection...... *");
           datagramSocket.close(); // step 7
       }

    }
}
