package coding;

public class LeastCommonMultiplier {
    public static void main(String[] args) {

        int a = 15;
        int b = 20;

        int common = (a * b) / lcm(a, b);
        System.out.println("LCM of " + a + " and " + b + " is: " + common);
    }
    public static int lcm(int a, int b) {
        if (b == 0) {
            return a;
        }
        return lcm(b, a % b);
    }
}
