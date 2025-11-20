package arrays;

public class TraversingArrays {
    public static void main(String[] args) {
        // FOREACH LOOP or Enhanced ForLoop
        /*
         for(data-type item : collections){
             //do something
          }
        */

        int[] numbers = {10, 20, 30, 40, 50};
        for(int i = 0; i < numbers.length; i++){
            System.out.println("Value : "+numbers[i]);
        }

        System.out.println("#########  Using ForEach Loop  #########");
        for(int number : numbers){
            System.out.println("Value : "+number);
        }

        System.out.println("#########  Limitations of ForEach Loop  #########");

        for(int i = 0; i < numbers.length; i++){
            numbers[i] = numbers[i] + 1;
            System.out.println("Increased Value : "+numbers[i]);
        }
        // above code can not be achieved using forEach loop due to below
        // limitations of ForEach loop
        // 1. ForEach loops does not keep track of index
        // 2. ForEach loops are not the right choice when have to modify elements in collections

        System.out.println("#########  Modifying Values Using ForEach Loop  #########");
        for(int i = 0; i < numbers.length; i++){
            numbers[i] = numbers[i] + 1;
            System.out.println("Modified Value : "+numbers[i]);
        }

        System.out.println("#########  Printing Modified Values Using ForEach Loop  #########");
        // trying to print modified values using forEach loop
        // but it will print original values as below
        // because in forEach loop variable is pointing to the value not to the memory location
        // so even if you modify the value at one place
        // this will not update as variable is pointing it to the same memory location
        // forEnhance loop if you modify value at one place and can not print it from another place

        for(int number : numbers){
            System.out.println("Updated  Value : "+number);
        }

        System.out.println("#########  Other Limitations of ForEach Loop  #########");
        // other limitations of ForEach loop
        // 1. ForEach loops does not allow to access index
        // 2. ForEach loops does not allow to modify elements in the collections
        // 3. ForEach loops does not allow to break the loop
        // 4. ForEach loops does not allow to use continue
        // 5. ForEach loops does not allow to use return
        // 6. ForEach loops is the best choice to retrieve the elements from collections
        // but its limitations is it is only applicable for arrays and collections and it
        // is not a general purpose loop.
        // below is traditional for loop whcih can print "Hello", but we can not
        // print this For Each loop

        System.out.println("#########  Printing Hello Using Normal For Loop  #########");
        for(int i = 0; i < 5; i++) {
            System.out.println("Hello");
        }
        System.out.println("#########  Printing Hello Using ForEach Loop  #########");
        // this can not be achieved in forEach loop
        for(int i : java.util.Arrays.asList(1,2,3,4,5)) {
            System.out.println("Hello");
        }

        // 7. By using normal for loop we can print array elements in the collections, in
        // original order or in reverse order. But using forEach loop we can print array
        // elements in original order but not in reverse order.

        System.out.println("#########  Printing Array Elements in Reverse Order Using Normal For Loop  #########");
        // this can not be achieved in forEach loop

        System.out.println("REVERSED ARRAY");
        for(int i = numbers.length-1; i >= 0; i--) {
            System.out.println("Reversed Value : " + numbers[i]);
        }
    }
}
