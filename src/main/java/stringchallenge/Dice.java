package stringchallenge;

public class Dice {

     int rollDice() {
        double random = Math.random() * 6 + 1;
         return (int) Math.ceil(random);

    }

    public static void main(String[] args) {
         Dice dice = new Dice();
         int dice1, dice2;
        for(int i = 0; i < 10; i++) {
            System.out.println("Roll " + (i + 1) + ":");
            dice1 = dice.rollDice();
            dice2 = dice.rollDice();
            System.out.println("Dice 1: " + dice1);
            System.out.println("Dice 2: " + dice2);
            System.out.println();
        }

    }
}
