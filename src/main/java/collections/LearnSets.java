package collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class LearnSets {

    public static void main(String[] args) {

        //Set<Integer> set = new HashSet<>();
        //Set<Integer> set = new LinkedHashSet<>();


        Set<Integer> set = new TreeSet<>();

        set.add(50);
        set.add(30);
        set.add(40);
        set.add(10);
        set.add(20);

        //set.remove(20);

        //set.stream().sorted().distinct();

        System.out.println(set);
    }
}
