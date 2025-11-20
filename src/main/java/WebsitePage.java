import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.URL;
import java.net.URLConnection;


public class WebsitePage {


    public static void main(String[] args) throws IOException {

        System.out.println(" A Single Thread  is Running " );

        try {
           URL url = new URL("http://www.google.com");
            InetAddress ip = InetAddress.getByName("www.google.com");
            System.out.println("IP address of www.google.com: " + ip.getHostAddress());
            URLConnection myUrlConnection = url.openConnection();
            BufferedReader br = new BufferedReader(new InputStreamReader(myUrlConnection.getInputStream()));
            String myLine;
            while ((myLine = br.readLine()) != null) {
                System.out.println(myLine);
            }
            br.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }


}
