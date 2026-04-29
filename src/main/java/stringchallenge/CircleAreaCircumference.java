package stringchallenge;

import java.util.Scanner;

class CircleAreaCircumference {

    double radius;

     CircleAreaCircumference(double radius) {
        this.radius = radius;
    }

    public double calculateArea(double radius) {
        return Math.PI * Math.pow(radius, 2);
    }

    public double getCircumference(double radius) {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
       return "CircleArea and Circumference {"
               + "radius in mm= " + radius
               + ", Circumference in mm= " + getCircumference(radius)
               + ", Area in mm^2= " + calculateArea(radius)
               + "}";
       }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();

        CircleAreaCircumference circle = new CircleAreaCircumference(radius);
        System.out.println("Radius of the Circle is : " + radius);
        System.out.println(circle);

        input.close();
      }



}
