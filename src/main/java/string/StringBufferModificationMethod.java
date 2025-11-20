package string;

public class StringBufferModificationMethod {
    public static void main(String[] args) {
        // Create a StringBuffer object
        StringBuffer sb = new StringBuffer("Hello");

        // 1. append(): Adds text at the end of the StringBuffer
        sb.append(" World");
        System.out.println("After append(): " + sb); // Output: Hello World

        // 2. insert(): Inserts text at a specific position
        sb.insert(5, " Java");
        System.out.println("After insert(): " + sb); // Output: Hello Java World

        // 3. replace(): Replaces a portion of the StringBuffer with new text
        sb.replace(6, 10, "Programming");
        System.out.println("After replace(): " + sb); // Output: Hello Programming World

        // 4. delete(): Deletes a portion of the StringBuffer
        sb.delete(6, 18);
        System.out.println("After delete(): " + sb); // Output: Hello World

        // 5. deleteCharAt(): Deletes a single character at a specific position
        sb.deleteCharAt(5);
        System.out.println("After deleteCharAt(): " + sb); // Output: HelloWorld

        // 6. reverse(): Reverses the StringBuffer
        sb.reverse();
        System.out.println("After reverse(): " + sb); // Output: dlroW olleH

        // 7. setCharAt(): Sets a single character at a specific position
        sb.setCharAt(0, 'H');
        System.out.println("After setCharAt(): " + sb); // Output: Hello World

        // 8. setLength(): Sets the length of the StringBuffer
        sb.setCharAt(0, 'd');
        sb.reverse();
        sb.setLength(10);
        sb.insert(5, " ");
        System.out.println("After setLength(): " + sb); // Output: Hello World

    }
}
