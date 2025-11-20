package oops.polymrphism;


class Car {
    private boolean engine;
    private int cylinders;
    private String name;
    private int wheels;

    public Car(int cylinders, String name) {
        this.cylinders = cylinders;
        this.name = name;
        this.engine = true;
        this.wheels = 4;
    }

    public String startEngine() {
        return getClass().getSimpleName() + " -> startEngine()";
    }

    public String accelerate() {
        return getClass().getSimpleName() + " -> accelerate()";
    }

    public String brake() {
        return getClass().getSimpleName() + " -> brake()";
    }

    public int getCylinders() {
        return cylinders;
    }

    public String getName() {
        return name;
    }



    public double getTopSpeed() {
        return 160.0; // default
    }

    public double getFuelEfficiency() {
        return 10.0; // default km/l
    }
}


public class RuntimePolymorphismExample {

    public static void main(String[] args) {

            Car car = new Car(8, "Base car");
            System.out.println(car.startEngine());
            System.out.println(car.accelerate());
            System.out.println(car.brake());

            Mitsubishi mitsubishi = new Mitsubishi(6, "Outlander VRX 4WD");
            System.out.println(mitsubishi.startEngine());
            System.out.println(mitsubishi.accelerate());
            System.out.println(mitsubishi.brake());

            Ford ford = new Ford(6, "Ford Falcon");
            System.out.println(ford.startEngine());
            System.out.println(ford.accelerate());
            System.out.println(ford.brake());

            Holden holden = new Holden(6, "Holden Commodore");
            System.out.println(holden.startEngine());
            System.out.println(holden.accelerate());
            System.out.println(holden.brake());

            Tesla tesla = new Tesla(6, "Model X");
            System.out.println(tesla.startEngine());
            System.out.println(tesla.accelerate());
            System.out.println(tesla.brake());
        }

}
class Ford extends Car {

    public Ford(int cylinders, String name) {
        super(cylinders, name);
    }

    @Override
    public String startEngine() {
        return getClass().getSimpleName() + " -> startEngine()";
    }

    @Override
    public String accelerate() {
        return getClass().getSimpleName() + " -> accelerate()";
    }

    @Override
    public String brake() {
        return getClass().getSimpleName() + " -> brake()";
    }


    @Override
    public double getTopSpeed() {
        return 220.0; // Ford's specific top speed
    }

    @Override
    public double getFuelEfficiency() {
        return 12.5;
    }
}

class Holden extends Car {

    public Holden(int cylinders, String name) {
        super(cylinders, name);
    }

    @Override
    public String startEngine() {
        return getClass().getSimpleName() + " -> startEngine()";
    }

    @Override
    public String accelerate() {
        return getClass().getSimpleName() + " -> accelerate()";
    }

    @Override
    public String brake() {
        return getClass().getSimpleName() + " -> brake()";
    }
}

class Mitsubishi extends Car {

    public Mitsubishi(int cylinders, String name) {
        super(cylinders, name);
    }

    @Override
    public String startEngine() {
        return getClass().getSimpleName() + " -> startEngine()";
    }

    @Override
    public String accelerate() {
        return getClass().getSimpleName() + " -> accelerate()";
    }

    @Override
    public String brake() {
        return getClass().getSimpleName() + " -> brake()";
    }
}

class Tesla extends Car {
    public Tesla(int cylinders, String name) {
        super(cylinders, name);
    }

    @Override
    public String startEngine() {
        return getClass().getSimpleName() + " -> powerOn() (Electric Start)";
    }

    @Override
    public String accelerate() {
        return getClass().getSimpleName() + " -> silent accelerate()";
    }

    @Override
    public String brake() {
        return getClass().getSimpleName() + " -> regenerative brake()";
    }

    @Override
    public double getTopSpeed() {
        return 250.0;
    }

    @Override
    public double getFuelEfficiency() {
        return 0.0; // Not applicable in L/km
    }

    public double getRangePerCharge() {
        return 520.0; // Additional Tesla-specific method
    }
}

