package oops.inheritance;

public class Car extends Vehicle {

    String model;

    void start(){
        super.start();
        System.out.println(this);
        System.out.println("Car is starting");
    }

    Car(){
        super(2);
        System.out.println("Car is being created");
    }



    public static void main(String[] args) {

        Car obj = new Car();

        System.out.println(obj.wheelsCount);
        System.out.println("Car Wheels are "+(obj.wheelsCount = 4) + " and the Color of car is  " +(obj.color = "Red ") +" while the Model  is  "+(obj.model = " Tesla"));
        obj.start();
        obj.accelerate();
    }


}
