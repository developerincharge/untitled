package string;

public class StringBufferAndBuilder {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        String str = "";
        for(int i = 0; i < 10000; i++) {
            str += "a";
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Time Taken by String    :   " + (endTime - startTime)+ "ms");

        startTime = System.currentTimeMillis();

        StringBuffer strBuffer = new StringBuffer();
        for(int i =0; i < 10000; i++) {
            strBuffer.append("a");

        }

        endTime = System.currentTimeMillis();
        System.out.println("Time Taken by StringBuffer :   " + (endTime - startTime)+ "ms");

        startTime = System.currentTimeMillis();

        StringBuilder strBuilder = new StringBuilder();
        for(int i =0; i < 10000; i++) {
            strBuffer.append("a");

        }

        endTime = System.currentTimeMillis();
        System.out.println("Time Taken by StringBuilder :   " + (endTime - startTime)+ "ms");
    }
}
