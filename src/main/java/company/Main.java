package company;

import java.net.URI;
import java.net.URISyntaxException;

public class Main {

    public static void main(String[] args) throws URISyntaxException {

        //URN, URL, URI, UUID;

        // <URN> == : "urn:  " <NID> ":" <NSS>
      //  <URN> ::= <NID> ":" <NSS>  <URN> == : "urn:  " <NID> ":" <NSS>
      //  <NID> ::= <NID-prefix> | <NID-prefix> "-" <NID-suffix>
      //  <NID-prefix> ::= <NID-prefix-1> | <NID-prefix-2> | <NID-prefix-3> | <NID-prefix-4>
      //  <NID-prefix-1> ::= "xri" | "XRI"
      //  <NID-prefix-2> ::= "urn" | "URN"
      //  <NID-prefix-3> ::= "tag" | "TAG"
      //  <NID-prefix-4> ::= "uuid" | "UUID"
      //  <NID-suffix> ::= <NID-suffix-1> | <NID-suffix-2> | <NID-suffix-3> | <NID-suffix-4>
        //  <NID-suffix-1> ::= <NID-suffix-1-1> | <NID-suffix-1-2>


      // [schema:] schema-specific part
      // [authority:] authority-specific part
        //file, FTP, HTTP, HTTPS, LDAP, mailto, tel, urn, magnet, : torrent, urn:uuid, urn:xri, urn:xri:[!]

        //String website = "https://www.iechusaini.org/";

        URI webURI = new URI("ftp", "www.iechusaini.org", "/", null);

        getURI(webURI);
//        URI uri = new URI();

//        URI uria;
//        uria = URI.create(uri);
//        uria = URI.create("https://www.iechusaini.org/");


    }


    static void getURI(URI myUri){

        System.out.println(myUri.getAuthority());
        System.out.println(myUri.getPath());
        System.out.println(myUri.getHost());
        System.out.println(myUri.getPort());
        System.out.println(myUri.getScheme());
        System.out.println(myUri.getQuery());
    }
}
