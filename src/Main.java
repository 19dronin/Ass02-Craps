import java.util.Random;
import java.util.Scanner;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {

        Random rand = new Random();
        Scanner input = new Scanner(System.in);

        boolean playAgain = true;

        while (playAgain)
        {
            System.out.print("Initial roll - press Enter to roll");
            input.nextLine();

            int roll1 = rand.nextInt(1, 7);
            int roll2 = rand.nextInt(1, 7);
            int sum = roll1 + roll2;

            System.out.println("You rolled: " + roll1 + " + " + roll2 + " = " + sum);

            boolean roundOver = false;

            if (sum == 2 || sum == 3 || sum == 12)
            {
                System.out.println("Craps (crapped out). You lose!");
                roundOver = true;
            }
            else if (sum == 7 || sum == 11)
            {
                System.out.println("Natural! You win!");
                roundOver = true;
            }
            else
            {
                int point = sum;
                System.out.println("Point is set to: " + point);
                System.out.println("Status: Trying for point " + point +
                        " (hit " + point + " to win, 7 to lose).");

                boolean pointAchieved = false;

                while (!pointAchieved && !roundOver) {
                    System.out.print("Press Enter to roll again");
                    input.nextLine();

                    roll1 = rand.nextInt(1, 7);
                    roll2 = rand.nextInt(1, 7);
                    sum = roll1 + roll2;

                    System.out.println("You rolled: " + roll1 + " + " + roll2 + " = " + sum);

                    if (sum == point) {
                        System.out.println("Made point " + point + ". You win!");
                        pointAchieved = true;
                        roundOver = true;
                    } else if (sum == 7) {
                        System.out.println("Got a seven. You lose!");
                        roundOver = true;
                    } else {
                        System.out.println("Status: Trying for point " + point);
                    }
                }
            }
            System.out.print("\nPlay again? (y/n): ");
            String ans = input.nextLine().trim().toLowerCase();
            playAgain = ans.startsWith("y");
            System.out.println();
            System.out.print("");
        }
    }
}