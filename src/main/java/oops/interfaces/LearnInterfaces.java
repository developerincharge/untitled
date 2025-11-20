package oops.interfaces;

public class LearnInterfaces {

    public static void main(String[] args) {

        Dog dog = new Dog();
        dog.eats();
        dog.giveBirth();

        Monkey monkey = new Monkey();
        monkey.walks();
        monkey.giveBirth();
    }
}

interface Mammals{
    void walks();
    void giveBirth();
}

interface Animal{
     void eats();
     void giveBirth();

     default void legs(int qty){
     }
}

class Dog implements Animal{

    @Override
    public void eats() {
        System.out.println("Dog is eating");
    }


    @Override
    public void giveBirth(){
        System.out.println("Dog is giving birth to a puppy");
    }
}
class Monkey implements Animal, Mammals {

    @Override
    public void eats() {

    }

    @Override
    public void walks() {
        System.out.println("Monkey is Climbing tree");
    }

    @Override
    public void giveBirth(){
        System.out.println("Monkey give birth to a Child");
    }
}