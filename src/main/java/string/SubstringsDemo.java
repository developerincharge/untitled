package string;

public class SubstringsDemo {
    public static void main(String[] args) {

        String str = "Hello World!";
        System.out.println(str.substring(6));
        System.out.println(str.substring(6, 11));
        System.out.println(str.substring(6, 11).substring(1, 3));


        String str1 = "Java Programming is fun!";
        System.out.println(str1.substring(0,4));
        System.out.println(str1.substring(5));
        System.out.println(str1.substring(5, 16));
        System.out.println(str1.substring(20));

        String url = "https://www.sub.example.com";
        System.out.println(url.substring(url.lastIndexOf("/") + 1));
        System.out.println(url.indexOf("www.") + 7);
        String domain1 = url.substring(url.indexOf("www.") + 8, url.lastIndexOf("."));
        System.out.println(domain1);
        //System.out.println(url.indexOf(".") + 1);
        //System.out.println(url.lastIndexOf("."));
        String domain2 = url.substring(url.indexOf("www.") + 4, url.lastIndexOf("."));
        System.out.println(domain2);

         // processing variable length data
        String line = "John,Doe,30,Software Engineer";
        String[] parts = line.split(",");
        String firstName = parts[0];
        String lastName = parts[1];
        int age = Integer.parseInt(parts[2]);
        String job = parts[3];
        System.out.println(firstName + " "+ lastName);
        System.out.println("Age : " + age+ " ,  Title : "+ job);

         // printing it in a loop
        String line1 = "John,Doe,30,Software Engineer";
        String[] parts1 = line1.split(",");
        for(String part : parts1) {
            System.out.println(part);
        }

        //  Removing Prefix
        String fullName = "Mr. John Doe";
        String nameWithoutPrefix = fullName.substring(4);
        System.out.println(nameWithoutPrefix);

        //  Removing suffix
        String fileName = "example.txt";
        String nameWithoutSuffix = fileName.substring(0, fileName.lastIndexOf("."));
        System.out.println(nameWithoutSuffix);

    }
}
