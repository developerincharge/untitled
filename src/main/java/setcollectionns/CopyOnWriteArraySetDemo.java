package setcollectionns;

import java.util.*;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CopyOnWriteArraySetDemo {
    public static void main(String[] args) {
        // Step 1: Create a CopyOnWriteArraySet
        System.out.println("=== STEP 1: Creating CopyOnWriteArraySet ===");
        CopyOnWriteArraySet<String> concurrentSet = new CopyOnWriteArraySet<>();
        
        // Step 2: Basic Operations - Adding Elements
        System.out.println("\n=== STEP 2: Adding Elements ===");
        concurrentSet.add("Apple");
        concurrentSet.add("Banana");
        concurrentSet.add("Cherry");
        concurrentSet.add("Date");
        concurrentSet.add("Apple"); // Duplicate - won't be added
        
        System.out.println("Set after adding elements: " + concurrentSet);
        System.out.println("Size: " + concurrentSet.size());
        System.out.println("Contains 'Banana': " + concurrentSet.contains("Banana"));
        
        // Step 3: Iteration - Safe during modification
        System.out.println("\n=== STEP 3: Iteration Safety Demo ===");
        System.out.println("Initial set: " + concurrentSet);
        
        // Create an iterator
        Iterator<String> iterator = concurrentSet.iterator();
        
        // Add element while iterating (this is safe!)
        System.out.println("Adding 'Elderberry' during iteration...");
        concurrentSet.add("Elderberry");
        
        System.out.println("Iterating with original iterator (snapshot):");
        while (iterator.hasNext()) {
            System.out.println("  - " + iterator.next());
        }
        
        System.out.println("Current set after modification: " + concurrentSet);
        
        // Step 4: Removal Operations
        System.out.println("\n=== STEP 4: Removal Operations ===");
        System.out.println("Before removal: " + concurrentSet);
        concurrentSet.remove("Banana");
        System.out.println("After removing 'Banana': " + concurrentSet);
        
        boolean removed = concurrentSet.removeIf(element -> element.startsWith("C"));
        System.out.println("Removed elements starting with 'C': " + removed);
        System.out.println("Set after conditional removal: " + concurrentSet);
        
        // Step 5: Bulk Operations
        System.out.println("\n=== STEP 5: Bulk Operations ===");
        Collection<String> fruitsToAdd = Arrays.asList("Fig", "Grape", "Apple");
        concurrentSet.addAll(fruitsToAdd);
        System.out.println("After adding collection: " + concurrentSet);
        
        Collection<String> fruitsToRemove = Arrays.asList("Date", "Fig");
        concurrentSet.removeAll(fruitsToRemove);
        System.out.println("After removing collection: " + concurrentSet);
        
        // Step 6: Thread Safety Demonstration
        System.out.println("\n=== STEP 6: Thread Safety Demo ===");
        demonstrateThreadSafety();
        
        // Step 7: Performance Comparison
        System.out.println("\n=== STEP 7: Performance Characteristics ===");
        comparePerformance();
        
        // Step 8: When to Use CopyOnWriteArraySet
        System.out.println("\n=== STEP 8: Use Cases ===");
        explainUseCases();
    }
    
    private static void demonstrateThreadSafety() {
        CopyOnWriteArraySet<Integer> threadSafeSet = new CopyOnWriteArraySet<>();
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Thread 1: Adds elements
        executor.submit(() -> {
            for (int i = 0; i < 5; i++) {
                threadSafeSet.add(i);
                System.out.println(Thread.currentThread().getName() + " added: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        // Thread 2: Iterates (won't see concurrent modifications)
        executor.submit(() -> {
            Iterator<Integer> iterator = threadSafeSet.iterator();
            System.out.println(Thread.currentThread().getName() + " starting iteration:");
            while (iterator.hasNext()) {
                System.out.println(Thread.currentThread().getName() + " sees: " + iterator.next());
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        // Thread 3: Reads size
        executor.submit(() -> {
            for (int i = 0; i < 3; i++) {
                System.out.println(Thread.currentThread().getName() + " read size: " + threadSafeSet.size());
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        executor.shutdown();
        try {
            executor.awaitTermination(2, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Final set: " + threadSafeSet);
    }
    
    private static void comparePerformance() {
        System.out.println("Performance Characteristics:");
        System.out.println("1. READ operations: Very fast (no locking required)");
        System.out.println("2. WRITE operations: Expensive (creates new copy of array)");
        System.out.println("3. ITERATION: Fast and thread-safe (works on snapshot)");
        System.out.println("4. MEMORY: Higher memory usage due to copying");
        
        // Small performance demo
        CopyOnWriteArraySet<Integer> cowSet = new CopyOnWriteArraySet<>();
        HashSet<Integer> hashSet = new HashSet<>();
        
        // Write performance comparison
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            cowSet.add(i);
        }
        long cowTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            hashSet.add(i);
        }
        long hashSetTime = System.nanoTime() - startTime;
        
        System.out.println("\nWrite Performance (1000 elements):");
        System.out.println("CopyOnWriteArraySet: " + cowTime / 1000 + " microseconds");
        System.out.println("HashSet: " + hashSetTime / 1000 + " microseconds");
        System.out.println("CopyOnWriteArraySet is " + (cowTime / hashSetTime) + "x slower for writes");
    }
    
    private static void explainUseCases() {
        System.out.println("✓ BEST Use Cases for CopyOnWriteArraySet:");
        System.out.println("  1. Read-heavy, write-rarely scenarios");
        System.out.println("  2. Event listener lists");
        System.out.println("  3. Snapshot-based iterations");
        System.out.println("  4. When thread safety is required without explicit synchronization");
        
        System.out.println("\n✗ POOR Use Cases:");
        System.out.println("  1. Write-heavy scenarios");
        System.out.println("  2. Large datasets (due to memory overhead)");
        System.out.println("  3. Real-time applications where write latency matters");
        
        System.out.println("\nExample: Event Listener Management");
        EventManager eventManager = new EventManager();
        eventManager.demoEventListenerManagement();
    }
}

// Example class demonstrating real-world usage
class EventManager {
    private CopyOnWriteArraySet<EventListener> listeners = new CopyOnWriteArraySet<>();
    
    interface EventListener {
        void onEvent(String event);
    }
    
    public void addListener(EventListener listener) {
        listeners.add(listener);
        System.out.println("Listener added. Total listeners: " + listeners.size());
    }
    
    public void removeListener(EventListener listener) {
        listeners.remove(listener);
        System.out.println("Listener removed. Total listeners: " + listeners.size());
    }
    
    public void fireEvent(String event) {
        // Iteration is safe even if listeners are added/removed during event processing
        for (EventListener listener : listeners) {
            listener.onEvent(event);
        }
    }
    
    public void demoEventListenerManagement() {
        System.out.println("\n--- Event Listener Demo ---");
        
        // Create listeners
        EventListener listener1 = event -> System.out.println("Listener 1 received: " + event);
        EventListener listener2 = event -> System.out.println("Listener 2 received: " + event);
        EventListener listener3 = event -> System.out.println("Listener 3 received: " + event);
        
        // Add listeners
        addListener(listener1);
        addListener(listener2);
        
        // Fire event
        System.out.println("Firing first event:");
        fireEvent("UserLoggedIn");
        
        // Add listener during iteration (thread-safe)
        System.out.println("\nAdding listener during event processing:");
        addListener(listener3);
        
        System.out.println("Firing second event:");
        fireEvent("DataUpdated");
        
        // Remove listener
        removeListener(listener1);
        
        System.out.println("Firing final event:");
        fireEvent("ApplicationShutdown");
    }
}