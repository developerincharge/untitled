package string;

public class UsingStringBuffer {
    public static void main(String[] args) {
        // Using default constructor
        StringBuffer stringBuffer1 = new StringBuffer();

        // using String Literal
        StringBuffer stringBuffer2 = new StringBuffer("Hello");
        System.out.println(stringBuffer2);

        // Using initial Capacity
        int initialCapacity = 20;
        StringBuffer stringBuffer3 = new StringBuffer(initialCapacity);


        // Using String Builder Object
        StringBuilder stringBuilder = new StringBuilder("Hello"); // not a thread safe
        StringBuffer stringBuffer4 = new StringBuffer(stringBuilder);
        StringBuffer stringBuffer5 = new StringBuffer(stringBuilder+ " Worldbbbbbbbbbbbbbbbbbbbbbbbbbbbbb" +
                "bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb" +
                "bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb");
        System.out.println(stringBuffer4.capacity());
        System.out.println(stringBuffer5.capacity());




    }
}
