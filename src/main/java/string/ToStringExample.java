package string;

public class ToStringExample {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");

        String string = sb.toString();
        System.out.println(string);

        // no modification allowed to toString() , it's final from the Parent Object class

    }
}
