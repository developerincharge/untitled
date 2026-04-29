package loops;

public class ForEachLoop {
    public static void main(String[] args) {
        String[] names = {"John", "Jane", "Doe", "Ram", "Sham", "Rizvi", "Mohan"};
        printNames(names);

        printNameForEach(names);
    }

    public static void printNames(String[] names) {
        System.out.println("\nUsing for-loop:");
        for (int i = 0; i < names.length; i++) {
            System.out.print(" "+names[i]);
        }
            System.out.println("\nUsing for-each loop:");
    }
    public static void printNameForEach(String[] names) {
        for (String name : names) {
            System.out.print(" "+name);
        }
    }
}
