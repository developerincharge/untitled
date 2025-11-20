package company;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetAddressDemo {

    public static void main(String[] args) throws UnknownHostException {

        InetAddress names[] = new InetAddress[]{InetAddress.getByName("www.iechusaini.org")};

        for (InetAddress name : names) {
            System.out.println(name);
        }
    }
}
