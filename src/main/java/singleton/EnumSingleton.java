package singleton;

public enum EnumSingleton {
    INSTANCE;


    public static void main(String[] args) {

        EnumSingleton singleton1 = EnumSingleton.INSTANCE;
        EnumSingleton singleton2 = EnumSingleton.INSTANCE;

        System.out.println("Are both instances the same? " + (singleton1 == singleton2));

        singleton1.showMessage();
        singleton2.doBusinessLogic();
    }
    
    // Constructor is called only once
    private EnumSingleton() {
        System.out.println("EnumSingleton instance created!");
    }
    
    public void showMessage() {
        System.out.println("Hello from EnumSingleton! Instance: " + this);
    }
    
    // Business methods
    public void doBusinessLogic() {
        System.out.println("Performing business logic...");
    }
}