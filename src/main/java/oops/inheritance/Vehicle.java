package oops.inheritance;

public class Vehicle {

   final int gears = 4;

    int wheelsCount;
    String color;


    public static void main(String[] args) {
       Vehicle  v1 = new Vehicle(2);
       //v1.gears = 4;
    }

    Vehicle(){
        System.out.println("Creating a Vehicle instance");
    }
    Vehicle(int wheelsCount){
        this.wheelsCount = wheelsCount;
        System.out.println("Creating wheel for Vehicle" );
    }

    void start(){
        System.out.println("Vehicle is starting");
    }

    final void accelerate(){
        System.out.println("Vehicle is accelerating");
    }

}
