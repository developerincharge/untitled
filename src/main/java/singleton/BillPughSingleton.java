package singleton;

public class BillPughSingleton {


    public static void main(String[] args) {
        BillPughSingleton instance1 = BillPughSingleton.getInstance();
        instance1.showMessage();

        BillPughSingleton instance2 = BillPughSingleton.getInstance();
        instance2.showMessage();
        System.out.println("Are both instances the same? " + (instance1 == instance2));
    }
    
    private BillPughSingleton() {
        System.out.println("BillPughSingleton instance created!");
    }
    
    // Private static inner class that contains the instance
    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }
    
    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    public void showMessage() {
        System.out.println("Hello from BillPughSingleton! Instance: " + this);
    }
}