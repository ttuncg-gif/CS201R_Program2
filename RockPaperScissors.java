import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public static void playRPS(Scanner input) {
        System.out.println("\nROCK PAPER SCISSORS");
        Random r = new Random();
        boolean keep = true;
        while (keep) {
            System.out.print("Enter 0 (rock), 1 (paper), 2 (scissors) or Q to quit: ");
            String line = input.nextLine().trim().toUpperCase();
            if (line.equals("Q"))
                break;
            if (line.isEmpty())
                continue;
            char c = line.charAt(0);
            if (!Character.isDigit(c))
                continue;
            int user = Character.getNumericValue(c);
            if (user < 0 || user > 2) {
                System.out.println("Invalid choice.");
                continue;
            }
            int comp = r.nextInt(3);
            System.out.printf("You: %s  Computer: %s%n", choiceName(user), choiceName(comp));
            if (user == comp)
                System.out.println("Tie!");
            else if ((user == 0 && comp == 2) || (user == 1 && comp == 0) || (user == 2 && comp == 1))
                System.out.println("You win!");
            else
                System.out.println("You lose.");
        }
    }

    public static void playRPSSpock(Scanner input) {
        System.out.println("\nROCK PAPER SCISSORS SPOCK");
        Random r = new Random();
        boolean keep = true;
        while (keep) {
            System.out.print("Enter 0 (rock), 1 (paper), 2 (scissors), 3 (spock) or Q to quit: ");
            String line = input.nextLine().trim().toUpperCase();
            if (line.equals("Q"))
                break;
            if (line.isEmpty())
                continue;
            char c = line.charAt(0);
            if (!Character.isDigit(c))
                continue;
            int user = Character.getNumericValue(c);
            if (user < 0 || user > 3) {
                System.out.println("Invalid choice.");
                continue;
            }
            int comp = r.nextInt(4);
            System.out.printf("You: %s  Computer: %s%n", choiceNameExtended(user), choiceNameExtended(comp));
            if (user == comp)
                System.out.println("Tie!");
            else {
                // determine winner with full rule set
                if (isWinExtended(user, comp))
                    System.out.println("You win!");
                else
                    System.out.println("You lose.");
            }
        }
    }

    private static String choiceName(int v) {
        switch (v) {
            case 0:
                return "Rock";
            case 1:
                return "Paper";
            default:
                return "Scissors";
        }
    }

    private static String choiceNameExtended(int v) {
        switch (v) {
            case 0:
                return "Rock";
            case 1:
                return "Paper";
            case 2:
                return "Scissors";
            default:
                return "Spock";
        }
    }

    private static boolean isWinExtended(int user, int comp) {
        // returns true if user beats comp
        // 0 rock, 1 paper, 2 scissors, 3 spock
        if (user == 2 && comp == 1)
            return true; // scissors cuts paper
        if (user == 1 && comp == 0)
            return true; // paper covers rock
        if (user == 0 && comp == 2)
            return true; // rock crushes scissors
        if (user == 1 && comp == 3)
            return true; // paper exposes spock (paper beats spock)
        if (user == 3 && comp == 0)
            return true; // spock pulverizes rock
        if (user == 3 && comp == 2)
            return true; // spock beats scissors
        return false;
    }
}
