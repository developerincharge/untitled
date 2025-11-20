package servers;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

//import static servers.ServerClientMain.handleClient;

public class DatagramServerDemo {


    private static final int PORT = 2082;

    private static DatagramSocket datagramSocket;

    private static DatagramPacket inPacket, outPacket;

    private static byte[] buffer;



    public static void main(String[] args) {

        System.out.println("\nOPENING PORT:    " + PORT );
        System.out.println();
        try {
            datagramSocket = new DatagramSocket(PORT);   // Step 1
        } catch (SocketException e) {
            System.out.println("UNABLE TO OPEN PORT:  " + PORT);
            System.out.println("ERROR  :  "+  e.getMessage());
            System.exit(1);
        }
        handleClient();
    }

    public static void handleClient() {

        try {
            String messageIn , messageOut;
            int numMessages = 0;
            InetAddress clientAddress = null;
            int clientPort;

            do {
                buffer = new byte[256];  //Step 2
                inPacket = new DatagramPacket(buffer, buffer.length);  //Step 3
                datagramSocket.receive(inPacket);  //Step 4

                clientAddress = inPacket.getAddress();  //Step 5
                clientPort = inPacket.getPort();

                messageIn = new String(inPacket.getData(), 0, inPacket.getLength());  //Step 6
                System.out.println("Message Received: " + messageIn);
                numMessages++;
                messageOut = "Message " + numMessages + " : "+ messageIn;
                outPacket = new DatagramPacket(messageOut.getBytes(), messageOut.length(), clientAddress, clientPort); //step 7
                datagramSocket.send(outPacket); //step 8
                System.out.println("MESSAGE  "+ messageOut +" RECEIVED:   TO SERVER : " + clientAddress + " : " + clientPort);

            } while (true);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("ERROR  :"+  e.getMessage());
        }
        finally {
            System.out.println("\n CLOSING PORT:    " + PORT+ " CONNECTION");
            datagramSocket.close();
        }
    }
}
