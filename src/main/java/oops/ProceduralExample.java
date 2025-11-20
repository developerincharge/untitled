package oops;

public class ProceduralExample {
    public static void main(String[] args) {

        double length = 10.5;
        double width = 5.8;

        double area = calculateArea(length, width);

        System.out.println("The Area of the rectangular is " + area);
    }

    private static double calculateArea(double length, double width) {

          return length * width;
    }
}
