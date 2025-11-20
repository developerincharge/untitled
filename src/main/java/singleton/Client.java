package singleton;

class Test {
    private static Test t = null;

    private Test() {
        // private constructor to prevent instantiation
    }
    // static Factory method to get the single instance of the class
    public static Test getTest() {
        if (t == null) {
            t = new Test();
        }
        return t;
    }
}

public class Client {

    public static void main(String[] args) {

        System.out.println("Hello from Singleton!");

        System.out.println("###########################" );
        System.out.println("Creating first instance of Test class" );
        Test obj1 = Test.getTest();
        System.out.println(obj1.hashCode());
        System.out.println("Creating second instance of Test class" );
        Test obj2 = Test.getTest();
        System.out.println(obj2.hashCode());
        System.out.println("Creating third instance of Test class" );
        Test obj3 = Test.getTest();
        System.out.println(obj3.hashCode());
        System.out.println("Creating fourth instance of Test class" );
        Test obj4 = Test.getTest();
        System.out.println(obj4.hashCode());
        System.out.println("All four instances have the same hash code, confirming Singleton behavior." );


    }
}
