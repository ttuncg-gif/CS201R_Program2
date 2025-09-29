import java.util.Random;
import java.util.Scanner;

public class Games {

    public static void lotteryGame(Scanner input) {
        System.out.println("\nWELCOME TO THE LOTTERY!!\n");
        Random rand = new Random();

        int lottery = rand.nextInt(90) + 10; // 10..99
        System.out.println("For the demostartion purpose of assignment lottery number: " + lottery);
        System.out.print("Enter your two-digit guess (10-99): ");
        String guessStr = input.nextLine().trim();

        int guess;
        try {
            guess = Integer.parseInt(guessStr);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Must be a number.");
            return;
        }

        if (guess < 10 || guess > 99) {
            System.out.println("Invalid two-digit number.");
            return;
        }

        System.out.println("Lottery number: " + lottery);

        int l1 = lottery / 10;
        int l2 = lottery % 10;
        int g1 = guess / 10;
        int g2 = guess % 10;

        if (guess == lottery) {
            System.out.println("Exact match! You win $10,000");
        } else if (g1 == l2 && g2 == l1) {
            System.out.println("Both digits match (different order)! You win $3,000");
        } else if (g1 == l1 || g1 == l2 || g2 == l1 || g2 == l2) {
            System.out.println("One digit matches. You win $1,000");
        } else {
            System.out.println("No match. Better luck next time.");
        }
    }

    public static void playCraps(Scanner input) {
        System.out.println("\nWELCOME TO CRAPS!!\n");
        Random rand = new Random();
        double netWorth = 50.0;

        while (true) {
            System.out.printf("Current net worth: $%.2f%n", netWorth);
            if (netWorth <= 0) {
                System.out.println("You have $0. Game over.");
                break;
            }
            System.out.print("Enter bet amount (or 0 to quit to menu): ");
            String line = input.nextLine().trim();
            double bet;
            try {
                bet = Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
                continue;
            }
            if (bet == 0)
                break;
            if (bet < 0 || bet > netWorth) {
                System.out.println("Invalid bet. Must be positive and <= net worth.");
                continue;
            }

            // initial roll
            int die1 = rand.nextInt(6) + 1;
            int die2 = rand.nextInt(6) + 1;
            int total = die1 + die2;
            System.out.printf("You rolled %d + %d = %d%n", die1, die2, total);

            if (total == 7 || total == 11) {
                netWorth += bet;
                System.out.println("You win!");
            } else if (total == 2 || total == 3 || total == 12) {
                netWorth -= bet;
                System.out.println("Craps! You lose.");
            } else {
                int point = total;
                System.out.println("Point is set to " + point + ". Rolling until point (win) or 7 (lose)...");
                boolean resolved = false;
                while (!resolved) {
                    die1 = rand.nextInt(6) + 1;
                    die2 = rand.nextInt(6) + 1;
                    total = die1 + die2;
                    System.out.printf("Rolled %d + %d = %d%n", die1, die2, total);
                    if (total == point) {
                        netWorth += bet;
                        System.out.println("You rolled the point! You win.");
                        resolved = true;
                    } else if (total == 7) {
                        netWorth -= bet;
                        System.out.println("Rolled a 7. You lose.");
                        resolved = true;
                    } else {
                        System.out.println("No decision yet. Rolling again...");
                    }
                }
            }
        }

        System.out.printf("Thanks for playing! You ended with $%.2f%n", netWorth);
    }

    // Helper to roll two six-sided dice (not used by other methods directly)
    private static int rollDice(Random rand) {
        int die1 = rand.nextInt(6) + 1;
        int die2 = rand.nextInt(6) + 1;
        return die1 + die2;
    }

    public static void playScraps(Scanner input) {
        System.out.println("\nWELCOME TO SCRAPS!! (3 eight-sided dice)\n");
        Random rand = new Random();
        double netWorth = 50.0;

        while (true) {
            System.out.printf("Current net worth: $%.2f%n", netWorth);
            if (netWorth <= 0) {
                System.out.println("You have $0. Game over.");
                break;
            }
            System.out.print("Enter bet amount (or 0 to quit to menu): ");
            String line = input.nextLine().trim();
            double bet;
            try {
                bet = Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
                continue;
            }
            if (bet == 0)
                break;
            if (bet < 0 || bet > netWorth) {
                System.out.println("Invalid bet. Must be positive and <= net worth.");
                continue;
            }

            int d1 = rand.nextInt(8) + 1;
            int d2 = rand.nextInt(8) + 1;
            int d3 = rand.nextInt(8) + 1;
            int sum = d1 + d2 + d3;
            System.out.printf("Rolled: %d, %d, %d -> sum = %d%n", d1, d2, d3, sum);

            // immediate checks
            if (d1 == 8 || d2 == 8 || d3 == 8) {
                netWorth += bet;
                System.out.println("One die is 8 -> Instant WIN!");
            } else if (sum == 9 || sum == 10 || sum == 14) {
                netWorth += bet;
                System.out.println("Sum is 9,10, or 14 -> WIN!");
            } else if (d1 == 1 || d2 == 1 || d3 == 1) {
                netWorth -= bet;
                System.out.println("One die is 1 -> Instant LOSE!");
            } else if (sum == 8 || sum == 20 || sum == 23 || sum == 24) {
                netWorth -= bet;
                System.out.println("Sum is 8,20,23,24 -> LOSE!");
            } else {
                int point = sum;
                System.out.println(
                        "Point set to " + point + ". Rolling until point (win) or single 8 or total 15 (lose)...");
                boolean resolved = false;
                while (!resolved) {
                    d1 = rand.nextInt(8) + 1;
                    d2 = rand.nextInt(8) + 1;
                    d3 = rand.nextInt(8) + 1;
                    sum = d1 + d2 + d3;
                    System.out.printf("Rolled: %d, %d, %d -> sum = %d%n", d1, d2, d3, sum);
                    if (sum == point) {
                        netWorth += bet;
                        System.out.println("You rolled the point! You win.");
                        resolved = true;
                    } else if (d1 == 8 || d2 == 8 || d3 == 8 || sum == 15) {
                        netWorth -= bet;
                        System.out.println("Rolled a single 8 or total 15 -> You lose.");
                        resolved = true;
                    } else {
                        System.out.println("No decision yet. Rolling again...");
                    }
                }
            }
        }

        System.out.printf("Thanks for playing Scraps! You ended with $%.2f%n", netWorth);
    }
}
