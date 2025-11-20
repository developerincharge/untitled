import java.io.InputStream;
import java.net.InetAddress;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

public class WebsiteHtml {

//    URLConnection;
//    ReadableByteChannel;
//    ByteBuffer;

    public static void main(String[] args) {


        try {
            InetAddress ip = InetAddress.getByName("www.google.com");
            System.out.println("IP address of www.google.com: " + ip.getHostAddress());
            URL url = new URL("https://www.google.com/");
            URLConnection urlConnection = url.openConnection();

            InputStream inputStream = urlConnection.getInputStream();
            ReadableByteChannel readableByteChannel = Channels.newChannel(inputStream);
            ByteBuffer byteBuffer = ByteBuffer.allocate(64);

            String line = null;
            while (readableByteChannel.read(byteBuffer) > 0) {
                System.out.println(new String(byteBuffer.array()));
                byteBuffer.clear();
            }
            readableByteChannel.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
