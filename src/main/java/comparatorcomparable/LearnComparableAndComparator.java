package comparatorcomparable;

import java.util.*;

public class LearnComparableAndComparator {

    public static void main(String[] args) {

        Animal a1 = new Animal(2, "Bull Dog", 60);
        Animal a2 = new Animal(2, "Al Saasion", 25);
        Animal a3 = new Animal(4, "Choawa Dog", 6);
        Animal a4 = new Animal(3, "Russain", 40);

        List<Animal> dogsBreed = new ArrayList<>();
        dogsBreed.add(a1);
        dogsBreed.add(a2);
        dogsBreed.add(a3);
        dogsBreed.add(a4);

        System.out.println(dogsBreed);



        dogsBreed.sort(Comparator.comparing(Animal::getAge));
        dogsBreed.sort(Comparator.comparing(Animal::getName));

        Collections.sort(dogsBreed);

        Collections.sort(dogsBreed, (d1, d2) ->{
            return d1.age - d2.age;});

        Collections.sort(dogsBreed, Comparator
                .comparing(Animal::getAge)
                .thenComparing(Animal::getName));

        Collections.sort(dogsBreed, new Comparator<Animal>() {
            @Override
            public int compare(Animal o1, Animal o2) {
                return Integer.compare(o1.weight, o2.weight);
            }
        });

        Collections.sort(dogsBreed, new Comparator<Animal>() {
            @Override
            public int compare(Animal o1, Animal o2) {
                return o1.name.compareTo(o2.name);
            }
        });

        Collections.sort(dogsBreed,(o1, o2) -> o1.name.compareTo(o2.name));

        System.out.println(dogsBreed);


        int a [][] = {
                {4, 5, 2},
                {5, 1, 2},
                {1, 4, 7}
        };

        Arrays.sort(a, (arr1 , arr2) -> {
            return arr1[0] - arr2[0];
        });
        for(int e[] : a){
            for(int element : e){
                System.out.print(element+" ");
            }
            System.out.println();
        }


    }
}
