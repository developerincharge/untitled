package oops.inheritance;

public class Car extends Vehicle {

    String model;
    int noOfWheels;
    int noOfDoors;
    int maxSpeed;
    String modelNumber;
    String company;

    public Car(String model, int noOfWheels, int noOfDoors,
               int maxSpeed, String modelNumber, String company) {
        this.model = model;
        this.noOfWheels = noOfWheels;
        this.noOfDoors = noOfDoors;
        this.maxSpeed = maxSpeed;
        this.modelNumber = modelNumber;
        this.company = company;
    }

    void start(){
        super.start();
        System.out.println(this);
        System.out.println("Car is starting");
    }

    Car(){
        super(2);
        System.out.println("Car is being created");
    }


    @Override
    public String toString() {
            return "MyCar{" +
                    "model='" + model + '\'' +
                    ", noOfWheels=" + noOfWheels + '\'' +
                    ", noOfDoors=" + noOfDoors + '\'' +
                    ", maxSpeed=" + maxSpeed + '\'' +
                    ", modelNumber='" + modelNumber + '\'' +
                    ", company='" + company + '\'' +
                    '}';
    }

    public static void main(String[] args) {
        Car tesla = new Car("Tesla", 4, 4, 250, "Model S", "Tesla Inc.");
        System.out.println(tesla);
        Car obj = new Car();

        System.out.println(obj.wheelsCount);
        System.out.println("Car Wheels are "+(obj.wheelsCount = 4) + " and the Color of car is  " +(obj.color = "Red ") +" while the Model  is  "+(obj.model = " Tesla"));
        obj.start();
        obj.accelerate();
    }


}
