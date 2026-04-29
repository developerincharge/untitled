package stringchallenge;

public class ArrayToString {

    public static void main(String[] args) {

//        char[] charArray = {'H', 'e', 'l', 'l', 'o'};
//        String str = new String(charArray);
//        System.out.println(str);

        String[] arr = new String[]{"This", "is", "the", "best", "and",
                "the", "most", "detailed", "course", "on", "Java", "Programming",
                "Language","in", "the", "internet."};
        StringBuilder sb = new StringBuilder();
        for(String str : arr){
            sb.append(str).append(" ");
        }
        String result1 = sb.toString().trim();
        System.out.print(result1);
        System.out.println();

        String result2 = String.join(" ", arr);
        System.out.println(result2);

    }
}
