import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n\nWELCOME TO YOUR GAMES!!");
        Scanner scanInput = new Scanner(System.in);

        char choice = 'Z';

        while (choice != 'Q') {
            choice = menu(scanInput);

            switch (choice) {
                case '1':
                    Games.lotteryGame(scanInput);
                    break;
                case '2':
                    Games.playCraps(scanInput);
                    break;
                case '3':
                    Games.playScraps(scanInput);
                    break;
                case '4':
                    // rock paper scissors
                    RockPaperScissors.playRPS(scanInput);
                    break;
                case '5':
                    RockPaperScissors.playRPSSpock(scanInput);
                    break;
                case '6':
                    PlayBlackjack.playBlackjack(scanInput);
                    break;
                case '7':
                    PlayHangman.playHangman(scanInput);
                    break;
                case 'Q':
                    System.out.println("Quitting. Thanks for playing!");
                    break;
                default:
                    System.out.println("Unknown option. Please choose again.");
            }
        }

        scanInput.close();
    }

    public static char menu(Scanner input) {
        System.out.println("\n====================");
        System.out.println("Choose a game:");
        System.out.println("1 - Lottery");
        System.out.println("2 - Craps");
        System.out.println("3 - Scraps");
        System.out.println("4 - Rock, Paper, Scissors");
        System.out.println("5 - Rock, Paper, Scissors, Spock");
        System.out.println("6 - Blackjack");
        System.out.println("7 - Hangman");
        System.out.println("Q - Quit");
        System.out.print("Enter selection: ");

        String line = input.nextLine().trim().toUpperCase();
        if (line.isEmpty())
            return 'Z';
        return line.charAt(0);
    }
}
