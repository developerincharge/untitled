package servers;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class UDPMainDemo {

    public static void main(String[] args) throws IOException {
         // create a datagram socket object
        DatagramSocket datagramSocket = new DatagramSocket(2082);  // Step 1
          //   create a buffer for receiving diagram
        byte[] buffer = new byte[256];  // Step 2
        // create a datagram packet object for incoming datagrams
        DatagramPacket datagramPacket = new DatagramPacket(buffer, buffer.length);  // Step 3
         // receive a incoming datagram
        datagramSocket.receive(datagramPacket);  // Step 4
        // get the client address
        InetAddress clientAddress = datagramSocket.getInetAddress();  // Step 5
        // get the client port number
        int clientPort = datagramPacket.getPort();  // Step 6
        String message = new String(datagramPacket.getData(), 0, datagramPacket.getLength());  // Step 7
        System.out.println("Received message from client: " + message);
        // create a buffer for sending diagram or response datagram
        byte[] sendBuffer = new byte[256];  // Step 8
        // create a datagram packet object for sending datagrams
        DatagramPacket outPacket = new DatagramPacket(message.getBytes(),message.getBytes().length, clientAddress, clientPort);  // Step 9 sendBuffer.length, clientAddress, clientPort);  // Step 9
       datagramSocket.send(outPacket);  // Step 10
        System.out.println("MESSAGE  " +message);
    }
}
