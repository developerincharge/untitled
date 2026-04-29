package gc;

import java.lang.ref.WeakReference;

public class GC {
    public static void main(String[] args) {

        Runtime runtime = Runtime.getRuntime();

        System.out.println("Total Memory: " + runtime.totalMemory());
        System.out.println("Free Memory: " + runtime.freeMemory());

        for (int i = 0; i < 100000; i++) {
            String str = new String("GC Example " + i);
        }

        System.out.println("After creating objects:");
        System.out.println("Total Memory: " + runtime.totalMemory());
        System.out.println("Free Memory: " + runtime.freeMemory());

        runtime.gc(); // Suggesting JVM to perform garbage collection

        System.out.println("After calling gc():");
        System.out.println("Total Memory: " + runtime.totalMemory());
        System.out.println("Free Memory: " + runtime.freeMemory());


        WeakReference<Phone> phoneWeakReference
                = new WeakReference<Phone>(new Phone("IPhone", 999));

        Phone phone = phoneWeakReference.get();
        System.out.println("Before nullifying strong reference: " + phone);
        System.gc();
        try{
            Thread.sleep(10000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        System.out.println("Requesting Garbage Collection...");
        //System.out.println("After Running System.gc(): " + phone);
        System.out.println(phoneWeakReference.get());



    }
}
class Phone{
    String model;
    int price;

    public Phone(String model, int price) {
        this.model = model;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "model='" + model + '\'' +
                ", price=" + price +
                '}';
    }

    //    @Override
//    protected void finalize() throws Throwable {
//        System.out.println("Phone object with model " + model + " is being garbage collected");
//    }
}