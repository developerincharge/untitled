package string;

public class ExtractDomain {

    public static String extractDomain(String url) {
        // Handle null or empty input
        if (url == null || url.isEmpty()) {
            return "";
        }
        // Remove the protocol (http:// or https://) if present
        if (url.startsWith("http://")) {
            url = url.substring(7); // Remove "http://"
        } else if (url.startsWith("https://")) {
            url = url.substring(8); // Remove "https://"
        }
        // Remove any path or parameters after the domain
        int slashIndex = url.indexOf('/');
        if (slashIndex != -1) {
            url = url.substring(0, slashIndex); // Keep only the domain part
        }
        // Return the extracted domain
        return url;
    }

    public static void main(String[] args) {

        ExtractDomain findDomain = new ExtractDomain();
        // Test cases
        System.out.println(findDomain.extractDomain("https://www.example.com")); // Output: "www.example.com"
        System.out.println(findDomain.extractDomain("www.example.com/path/to/page")); // Output: "www.example.com"
        System.out.println(findDomain.extractDomain(null)); // Output: ""
        System.out.println(findDomain.extractDomain("")); // Output: ""
    }

}
