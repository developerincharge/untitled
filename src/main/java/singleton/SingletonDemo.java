package singleton;

import java.util.*;
import java.util.concurrent.*;

public class SingletonDemo {
    
    // 1. Eager Initialization Singleton
    static class EagerSingleton {
        private static final EagerSingleton instance = new EagerSingleton();
        
        private EagerSingleton() {
            System.out.println("EagerSingleton instance created!");
        }
        
        public static EagerSingleton getInstance() {
            return instance;
        }
        
        public void showMessage() {
            System.out.println("Hello from EagerSingleton! Instance: " + this);
        }
    }
    
    // 2. Lazy Initialization Singleton
    static class LazySingleton {
        private static LazySingleton instance;
        
        private LazySingleton() {
            System.out.println("LazySingleton instance created!");
        }
        
        public static LazySingleton getInstance() {
            if (instance == null) {
                instance = new LazySingleton();
            }
            return instance;
        }
        
        public void showMessage() {
            System.out.println("Hello from LazySingleton! Instance: " + this);
        }
    }
    
    // 3. Thread-Safe Singleton with Synchronized Method
    static class ThreadSafeSingleton {
        private static ThreadSafeSingleton instance;
        
        private ThreadSafeSingleton() {
            System.out.println("ThreadSafeSingleton instance created!");
        }
        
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
    
    // 4. Double-Checked Locking Singleton
    static class DoubleCheckedLockingSingleton {
        private static volatile DoubleCheckedLockingSingleton instance;
        
        private DoubleCheckedLockingSingleton() {
            System.out.println("DoubleCheckedLockingSingleton instance created!");
        }
        
        public static DoubleCheckedLockingSingleton getInstance() {
            if (instance == null) {
                synchronized (DoubleCheckedLockingSingleton.class) {
                    if (instance == null) {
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
    
    // 5. Bill Pugh Singleton (Initialization-on-demand holder)
    static class BillPughSingleton {
        private BillPughSingleton() {
            System.out.println("BillPughSingleton instance created!");
        }
        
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
    
    // 6. Enum Singleton (Recommended Approach)
    enum EnumSingleton {
        INSTANCE;
        
        private EnumSingleton() {
            System.out.println("EnumSingleton instance created!");
        }
        
        public void showMessage() {
            System.out.println("Hello from EnumSingleton! Instance: " + this);
        }
        
        public void doBusinessLogic() {
            System.out.println("Performing business logic in EnumSingleton...");
        }
    }
    
    // 7. Real-world Example: Database Connection Manager
    static class DatabaseConnectionManager {
        private static volatile DatabaseConnectionManager instance;
        private Connection connection;
        private String connectionString;
        
        private DatabaseConnectionManager() {
            this.connectionString = "jdbc:mysql://localhost:3306/mydatabase";
            initializeConnection();
            System.out.println("DatabaseConnectionManager initialized!");
        }
        
        public static DatabaseConnectionManager getInstance() {
            if (instance == null) {
                synchronized (DatabaseConnectionManager.class) {
                    if (instance == null) {
                        instance = new DatabaseConnectionManager();
                    }
                }
            }
            return instance;
        }
        
        private void initializeConnection() {
            // Simulate database connection initialization
            System.out.println("Initializing database connection to: " + connectionString);
            // In real implementation, you would create actual database connection here
        }
        
        public void connect() {
            System.out.println("Connected to database: " + connectionString);
        }
        
        public void executeQuery(String query) {
            System.out.println("Executing query: " + query);
        }
        
        public String getConnectionInfo() {
            return "Database: " + connectionString + " | Manager Instance: " + this;
        }
    }
    
    // 8. Real-world Example: Configuration Manager
    static class ConfigurationManager {
        private static ConfigurationManager instance;
        private Properties properties;
        
        private ConfigurationManager() {
            properties = new Properties();
            loadConfiguration();
            System.out.println("ConfigurationManager initialized!");
        }
        
        public static synchronized ConfigurationManager getInstance() {
            if (instance == null) {
                instance = new ConfigurationManager();
            }
            return instance;
        }
        
        private void loadConfiguration() {
            // Simulate loading configuration from file
            properties.setProperty("app.name", "SingletonDemoApp");
            properties.setProperty("app.version", "1.0.0");
            properties.setProperty("database.url", "jdbc:mysql://localhost:3306/mydb");
            properties.setProperty("log.level", "INFO");
            System.out.println("Configuration loaded with " + properties.size() + " properties");
        }
        
        public String getProperty(String key) {
            return properties.getProperty(key);
        }
        
        public void displayConfig() {
            System.out.println("=== Application Configuration ===");
            properties.forEach((key, value) -> 
                System.out.println(key + " = " + value));
        }
    }



    public static void main(String[] args) {
        System.out.println("=== COMPLETE SINGLETON PATTERN DEMONSTRATION ===\n");
        
        // Test 1: Basic Singleton Patterns
        testBasicSingletons();
        
        // Test 2: Thread Safety Test
        testThreadSafety();
        
        // Test 3: Enum Singleton
        testEnumSingleton();
        
        // Test 4: Real-world Examples
        testRealWorldExamples();
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
    
    private static void testBasicSingletons() {
        System.out.println("1. BASIC SINGLETON PATTERNS TEST:");
        System.out.println("---------------------------------");
        
        // Eager Singleton
        System.out.println("\n--- EagerSingleton ---");
        EagerSingleton eager1 = EagerSingleton.getInstance();
        EagerSingleton eager2 = EagerSingleton.getInstance();
        System.out.println("Same instance? " + (eager1 == eager2));
        eager1.showMessage();
        eager2.showMessage();
        
        // Lazy Singleton - THIS IS THE ONE THAT WAS CAUSING ERROR
        System.out.println("\n--- LazySingleton ---");
        LazySingleton lazy1 = LazySingleton.getInstance();
        LazySingleton lazy2 = LazySingleton.getInstance();
        System.out.println("Same instance? " + (lazy1 == lazy2));
        lazy1.showMessage();
        lazy2.showMessage();
        
        // Thread Safe Singleton
        System.out.println("\n--- ThreadSafeSingleton ---");
        ThreadSafeSingleton threadSafe1 = ThreadSafeSingleton.getInstance();
        ThreadSafeSingleton threadSafe2 = ThreadSafeSingleton.getInstance();
        System.out.println("Same instance? " + (threadSafe1 == threadSafe2));
        threadSafe1.showMessage();
        threadSafe2.showMessage();
        
        // Bill Pugh Singleton
        System.out.println("\n--- BillPughSingleton ---");
        BillPughSingleton billPugh1 = BillPughSingleton.getInstance();
        BillPughSingleton billPugh2 = BillPughSingleton.getInstance();
        System.out.println("Same instance? " + (billPugh1 == billPugh2));
        billPugh1.showMessage();
        billPugh2.showMessage();
    }
    
    private static void testThreadSafety() {
        System.out.println("\n\n2. THREAD SAFETY TEST:");
        System.out.println("----------------------");
        
        ExecutorService executor = Executors.newFixedThreadPool(5);
        Set<DoubleCheckedLockingSingleton> instances = ConcurrentHashMap.newKeySet();
        
        System.out.println("Creating 5 threads to get DoubleCheckedLockingSingleton instance...");
        
        for (int i = 0; i < 5; i++) {
            final int threadId = i;
            executor.submit(() -> {
                DoubleCheckedLockingSingleton instance = DoubleCheckedLockingSingleton.getInstance();
                instances.add(instance);
                System.out.println("Thread " + threadId + " got instance: " + instance);
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(2, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Total unique instances created: " + instances.size());
        System.out.println("Thread safety verified: " + (instances.size() == 1));
    }
    
    private static void testEnumSingleton() {
        System.out.println("\n\n3. ENUM SINGLETON TEST:");
        System.out.println("-----------------------");
        
        EnumSingleton enum1 = EnumSingleton.INSTANCE;
        EnumSingleton enum2 = EnumSingleton.INSTANCE;
        
        System.out.println("Same instance? " + (enum1 == enum2));
        enum1.showMessage();
        enum2.showMessage();
        enum1.doBusinessLogic();
    }
    
    private static void testRealWorldExamples() {
        System.out.println("\n\n4. REAL-WORLD EXAMPLES:");
        System.out.println("-----------------------");
        
        // Database Connection Manager
        System.out.println("\n--- DatabaseConnectionManager ---");
        DatabaseConnectionManager db1 = DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager db2 = DatabaseConnectionManager.getInstance();
        System.out.println("Same instance? " + (db1 == db2));
        db1.connect();
        db1.executeQuery("SELECT * FROM users");
        System.out.println("Connection info: " + db1.getConnectionInfo());
        
        // Configuration Manager
        System.out.println("\n--- ConfigurationManager ---");
        ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();
        System.out.println("Same instance? " + (config1 == config2));
        System.out.println("App Name: " + config1.getProperty("app.name"));
        System.out.println("Database URL: " + config1.getProperty("database.url"));
        config1.displayConfig();
    }
}

// Mock Connection class for compilation
class Connection {
    // Mock connection class
}