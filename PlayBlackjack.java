import java.util.*;

public class PlayBlackjack {
    public static void playBlackjack(Scanner scanner) {
        System.out.println("\nWELCOME TO BLACKJACK!!\n");
        Random rand = new Random();

        boolean outerKeepPlaying = true;
        while (outerKeepPlaying) {
            // Create deck 1..52 and shuffle
            List<Integer> deck = new ArrayList<>();
            for (int i = 1; i <= 52; i++)
                deck.add(i);
            Collections.shuffle(deck, rand);
            int deckIndex = 0;

            List<Integer> playerHand = new ArrayList<>();
            List<Integer> dealerHand = new ArrayList<>();

            // initial deal: player, dealer, player, dealer
            playerHand.add(deck.get(deckIndex++));
            dealerHand.add(deck.get(deckIndex++));
            playerHand.add(deck.get(deckIndex++));
            dealerHand.add(deck.get(deckIndex++));

            boolean playerTurn = true;
            boolean playerBust = false;

            // Player turn
            while (playerTurn) {
                System.out.println("Player hand: " + getHandString(playerHand));
                System.out.println("Player total: " + getHandValue(playerHand));
                System.out.println("Dealer shows: " + cardToString(dealerHand.get(0)) + " and [hidden]");
                if (getHandValue(playerHand) > 21) {
                    System.out.println("Player busts!");
                    playerBust = true;
                    break;
                }
                System.out.print("Hit? (Y/N): ");
                String line = scanner.nextLine().trim().toUpperCase();
                if (!line.isEmpty() && line.charAt(0) == 'Y') {
                    playerHand.add(deck.get(deckIndex++));
                } else {
                    playerTurn = false;
                }
            }

            // Dealer turn
            boolean dealerBust = false;
            if (!playerBust) {
                System.out.println("\nDealer's turn.");
                System.out.println("Dealer hand: " + getHandString(dealerHand));
                while (getHandValue(dealerHand) <= 17) {
                    System.out.println("Dealer total: " + getHandValue(dealerHand) + " <= 17, dealer hits.");
                    dealerHand.add(deck.get(deckIndex++));
                    System.out.println("Dealer hand: " + getHandString(dealerHand));
                    if (getHandValue(dealerHand) > 21) {
                        dealerBust = true;
                        System.out.println("Dealer busts!");
                        break;
                    }
                }
                System.out.println("Dealer stands with total: " + getHandValue(dealerHand));
            }

            // Evaluate
            int pTotal = getHandValue(playerHand);
            int dTotal = getHandValue(dealerHand);

            System.out.println("\nFinal Hands:");
            System.out.println("Player: " + getHandString(playerHand) + " -> " + pTotal);
            System.out.println("Dealer: " + getHandString(dealerHand) + " -> " + dTotal);

            if (playerBust) {
                System.out.println("Player loses (busted).");
            } else if (dealerBust) {
                System.out.println("Dealer busted. Player wins!");
            } else if (pTotal > dTotal) {
                System.out.println("Player wins!");
            } else if (pTotal < dTotal) {
                System.out.println("Dealer wins.");
            } else {
                System.out.println("Push (tie).");
            }

            System.out.print("\nPlay another round of Blackjack? (Y/N): ");
            String again = scanner.nextLine().trim().toUpperCase();
            if (again.isEmpty() || again.charAt(0) != 'Y')
                outerKeepPlaying = false;
        }

        System.out.println("Thanks for playing!");
    }

    // Get Blackjack value of a card (1–13 -> 1–11, facecards worth 10)
    public static int getCardValue(int cardNumber) {
        int faceValue = (cardNumber - 1) % 13 + 1; // 1..13
        if (faceValue >= 10)
            return 10;
        return faceValue;
    }

    // Get the string of a hand for display
    public static String getHandString(List<Integer> hand) {
        List<String> cards = new ArrayList<>();
        for (int card : hand) {
            cards.add(cardToString(card));
        }
        return String.join(", ", cards);
    }

    // Convert a card number to suit and face (e.g., "Ace of Hearts")
    public static String cardToString(int cardNumber) {
        String[] suits = { "Hearts", "Diamonds", "Clubs", "Spades" };
        String[] faces = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };

        int faceIndex = (cardNumber - 1) % 13;
        int suitIndex = (cardNumber - 1) / 13;

        return faces[faceIndex] + " of " + suits[suitIndex];
    }

    // Compute Blackjack hand value with Ace handling (1 or 11)
    public static int getHandValue(List<Integer> hand) {
        int sum = 0;
        int aceCount = 0;
        for (int c : hand) {
            int face = (c - 1) % 13 + 1;
            if (face == 1) {
                aceCount++;
                sum += 11; // count ace as 11 for now
            } else if (face >= 10) {
                sum += 10;
            } else {
                sum += face;
            }
        }
        // reduce aces from 11 to 1 if bust
        while (sum > 21 && aceCount > 0) {
            sum -= 10; // change one ace 11->1
            aceCount--;
        }
        return sum;
    }
}
