package oops.incapsulation;

public class MainInEncapsulation {


     public static void printHello(){
         System.out.println("Hello Java");
     }

     public static void printHi(){
         System.out.println("Say Hi");
     }

     static{
         System.out.println(" static block called first");
     }


    static{
        System.out.println(" static block called second");
    }
    public static void main(String[] args) {

//         MainInEncapsulation.printHello();
//         printHi();
        Person p1 = new Person();

        p1.setAge(12);

        //Person.count = 50;
        System.out.println(p1.getAge());

        Person p2 = new Person();
        Person p3 = new Person();
        Person p4 = new Person();

        //System.out.println(Person.count);


        System.out.println(Math.PI);
        System.out.println(Math.max(10, 20));
        System.out.println(Math.min(10, 20));
        System.out.println(Math.random());
        System.out.println(Person.scientificName);

        System.out.println(Person.count);
    }

    static{
        System.out.println(" static block called third time");
    }

}
