import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Enumeration;


public class NetworkInterfaceDemo {

    public static void main(String[] args) {


//        NetworkInterface.getNetworkInterfaces();
//        NetworkInterface.getByName();
//        NetworkInterface.getByInetAddress();

        try {
            Enumeration<NetworkInterface> networkIe = NetworkInterface.getNetworkInterfaces();
//            NetworkInterface networkInterface = networkInterfaces.nextElement();
//            System.out.println(networkInterface.getName());
//            System.out.println("Network Display : \n");
//                System.out.println(networkInterface.getHardwareAddress());
//                System.out.println(networkInterface.getInetAddresses());
//                System.out.println(networkInterface.getInterfaceAddresses());
//                System.out.println(networkInterface.getMTU());
//                System.out.println(networkInterface.getParent());
            for (NetworkInterface element : Collections.list(networkIe)) {
                System.out.printf("%-8s  %-32s \n", element.getName(), element.getDisplayName());
            }

        } catch (SocketException e) {

        e.printStackTrace();

    }
}
}