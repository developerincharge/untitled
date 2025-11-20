package company;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

public class UrlComponent {

    public static void main(String[] args) throws IOException {

   String web = "https://www.iechusaini.org/blood-drive/";

   URL myUrl = new URL(web);
    getUrl(myUrl);

    }

    static void getUrl(URL url) throws IOException {
        System.out.println("Host  :  "+url.getHost());
        System.out.println("Path  :  "+url.getPath());
        System.out.println("REF  :  "+url.getRef());
        System.out.println("Protocol  :  "+url.getProtocol());
        System.out.println("Query  :  "+url.getQuery());
        System.out.println("Authority  :  "+url.getAuthority());
        System.out.println("Port  :  "+url.getPort());
        System.out.println("Default Port  :  "+url.getDefaultPort());
        System.out.println("File  :  "+url.getFile());
        System.out.println("User Info  :  "+url.getUserInfo());
        System.out.println("Content  :  "+url.getContent());
        System.out.println("External Form  :  "+url.toExternalForm());
        System.out.println("URL  :  "+ url);
        System.out.println("URL Connection  :  "+url.openStream());
        System.out.println("URL Connection  :  "+url.openStream());
        System.out.println("URL Connection  :  "+url.openConnection());


    }
}
