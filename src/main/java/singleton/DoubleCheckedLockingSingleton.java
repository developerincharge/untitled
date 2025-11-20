package singleton;

public class DoubleCheckedLockingSingleton {

    public static void main(String[] args) {
        DoubleCheckedLockingSingleton singleton1 = DoubleCheckedLockingSingleton.getInstance();
        singleton1.showMessage();

        DoubleCheckedLockingSingleton singleton2 = DoubleCheckedLockingSingleton.getInstance();
        singleton2.showMessage();

        System.out.println("Are both instances the same? " + (singleton1 == singleton2));
    }


    // volatile ensures multiple threads handle instance correctly
    private static volatile DoubleCheckedLockingSingleton instance;
    
    private DoubleCheckedLockingSingleton() {
        System.out.println("DoubleCheckedLockingSingleton instance created!");
    }
    
    public static DoubleCheckedLockingSingleton getInstance() {
        if (instance == null) { // First check (without synchronization)
            synchronized (DoubleCheckedLockingSingleton.class) {
                if (instance == null) { // Second check (with synchronization)
                    instance = new DoubleCheckedLockingSingleton();
                }
            }
        }
        return instance;
    }
    
    public void showMessage() {
        System.out.println("Hello from DoubleCheckedLockingSingleton! Instance: " + this);
    }
}