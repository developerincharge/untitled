package singleton;

public class EagerSingleton {

    public static void main(String[] args) {
        EagerSingleton singleton1 = EagerSingleton.getInstance();
        singleton1.showMessage();

        EagerSingleton singleton2 = EagerSingleton.getInstance();
        singleton2.showMessage();

        EagerSingleton singleton3 = EagerSingleton.getInstance();
        singleton3.showMessage();

        System.out.println("Are both instances the same? " + (singleton1 == singleton2 && singleton2 == singleton3));
    }
    // Private static instance created at class loading time
    private static final EagerSingleton instance = new EagerSingleton();
    
    // Private constructor to prevent instantiation
    private EagerSingleton() {
        System.out.println("EagerSingleton instance created!");
    }
    
    // Public method to provide access to the instance
    public static EagerSingleton getInstance() {
        return instance;
    }
    
    public void showMessage() {
        System.out.println("Hello from EagerSingleton! Instance: " + this);
    }
}