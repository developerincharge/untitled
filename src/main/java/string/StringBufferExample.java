package string;

public class StringBufferExample {
    public static void main(String[] args) {
        StringBuffer stringBuffer = new StringBuffer("Hello");
        System.out.println(stringBuffer);
        System.out.println("Address before appending :"+System.identityHashCode(stringBuffer));

        stringBuffer.append(" World");
        System.out.println(stringBuffer);
        System.out.println("Address  after appending :"+System.identityHashCode(stringBuffer));
    }
}
