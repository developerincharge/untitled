package oops.abstraction;

import oops.inheritance.Vehicle;

public class LearnAbstract {

    public static void main(String[] args) {

      ElectricCar ec = new ElectricCar();
      ec.chargeBattery();
      ec.autonomous(2);
      ec.honks();
    }

}

abstract class ElectricVehicle{

    abstract void chargeBattery();
    abstract int autonomous(int cloud);

}

class ElectricCar extends ElectricVehicle{

    @Override
    void chargeBattery() {
        System.out.println("Electric Car is charging");
    }
    @Override
    int autonomous(int cloud) {
        System.out.println("Electric Car is running");
      return cloud;
    }

    void honks(){
        System.out.println("Car is hocking");
    }
}

class ElectricScooter extends ElectricVehicle{

    @Override
    void chargeBattery() {

    }

    @Override
    int autonomous(int cloud) {
        return 0;
    }
}