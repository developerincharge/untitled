package singleton;

public class ThreadSafeSingleton {

    public static void main(String[] args) {
        ThreadSafeSingleton singleton1 = ThreadSafeSingleton.getInstance();
        singleton1.showMessage();

        ThreadSafeSingleton singleton2 = ThreadSafeSingleton.getInstance();
        singleton2.showMessage();

        System.out.println("Are both instances the same? " + (singleton1 == singleton2));
    }


    private static ThreadSafeSingleton instance;
    
    private ThreadSafeSingleton() {
        System.out.println("ThreadSafeSingleton instance created!");
    }
    
    // Synchronized method - thread safe but performance overhead
    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }
        return instance;
    }
    
    public void showMessage() {
        System.out.println("Hello from ThreadSafeSingleton! Instance: " + this);
    }
}