package company;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetAddressDemo1 {
    public static void main(String[] args) throws IOException {

        InetAddress myAddress = InetAddress.getByName("www.iechusaini.org");
       // System.out.println(myAddress.getAddress().toString());
        if(myAddress.isAnyLocalAddress()){
            System.out.println("yes");

        }else{
            System.out.println("No");
        }
    }
}
