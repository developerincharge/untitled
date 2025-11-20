package oops;

import java.util.Objects;

class Car {
    String model;
    int year;

    public Car(String model, int year) {
        this.model = model;
        this.year = year;
    }

//    public boolean equals(Object obj){
//        Car that = (Car)obj;
//        if(this.model.equals(that.model) && this.year == (that.year)){
//            return true;
//        }
//        return false;
//    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", year=" + year +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return year == car.year && Objects.equals(model, car.model);
    }

//    @Override
//    public int hashCode() {
//        int result = Objects.hashCode(model);
//        result = 31 * result + year;
//        return result;
//    }

    @Override
    public int hashCode(){
        int initialNumber = 31;
        initialNumber += model.hashCode();
        initialNumber += year;
        return initialNumber;

    }
}



public class LearnObjectClass {

    public static void main(String[] args) {
        Car obj1 = new Car("Honda", 2022);
        Car obj2 = new Car("Honda", 2022);
        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());

        System.out.println(obj1.equals(obj2));


        System.out.println(obj1.getClass().getSimpleName().toUpperCase());
    }
}
