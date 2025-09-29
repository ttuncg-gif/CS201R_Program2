import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class PlayHangman {

    public static void playHangman(Scanner input) {
        System.out.println("\nWELCOME TO HANGMAN!!\n");
        Random random = new Random();
        ArrayList<String> wordList = new ArrayList<>();

        // load words into the ArrayList
        try (Scanner fileScanner = new Scanner(new File("words.txt"))) {
            while (fileScanner.hasNextLine()) {
                String word = fileScanner.nextLine().trim().toLowerCase();
                if (!word.isEmpty()) {
                    wordList.add(word);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: words.txt file not found.");
            return;
        }

        if (wordList.isEmpty()) {
            System.out.println("The words.txt file is empty.");
            return;
        }

        boolean keepPlaying = true;

        while (keepPlaying) {
            String chosen = wordList.get(random.nextInt(wordList.size()));
            char[] guess = new char[chosen.length()];
            for (int i = 0; i < guess.length; i++)
                guess[i] = '_';

            int wrongGuesses = 0;
            int maxWrong = 6;
            ArrayList<Character> tried = new ArrayList<>();

            while (wrongGuesses < maxWrong) {
                System.out.println("\nWord: " + new String(guess));
                System.out.println("Wrong guesses left: " + (maxWrong - wrongGuesses));
                System.out.print("Enter a letter: ");
                String line = input.nextLine().trim().toLowerCase();
                if (line.isEmpty()) {
                    System.out.println("Please enter a letter.");
                    continue;
                }
                char ch = line.charAt(0);
                if (!Character.isLetter(ch)) {
                    System.out.println("Please enter a letter a-z.");
                    continue;
                }
                if (tried.contains(ch)) {
                    System.out.println("You already tried '" + ch + "'.");
                    continue;
                }
                tried.add(ch);

                boolean found = false;
                for (int i = 0; i < chosen.length(); i++) {
                    if (chosen.charAt(i) == ch) {
                        guess[i] = ch;
                        found = true;
                    }
                }
                if (!found) {
                    wrongGuesses++;
                    System.out.println("Nope!");
                } else {
                    System.out.println("Good guess!");
                }

                // check if done
                if (new String(guess).equals(chosen)) {
                    System.out.println("You guessed it! The word was: " + chosen);
                    break;
                }
            }

            if (wrongGuesses >= maxWrong) {
                System.out.println("Out of guesses. The word was: " + chosen);
            }

            System.out.print("Play another hangman? (Y/N): ");
            String again = input.nextLine().trim().toUpperCase();
            if (again.isEmpty() || again.charAt(0) != 'Y')
                keepPlaying = false;
        }

        System.out.println("Thanks for playing Hangman!");
    }
}
