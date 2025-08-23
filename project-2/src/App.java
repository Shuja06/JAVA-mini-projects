// Memory game implementation in JAVA

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class App {
  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(System.in);
    ArrayList<String> cards = new ArrayList<>();

    // Add 4 pairs of cards (total 8 cards)
    cards.add("A");
    cards.add("A");
    cards.add("B");
    cards.add("B");
    cards.add("C");
    cards.add("C");
    cards.add("D");
    cards.add("D");

    // shuffle the cards so their order is random
    Collections.shuffle(cards);

    // Board array (to show the state of the game)
    // Initially all cards are hidden (represented with " ")
    String[] board = new String[cards.size()];
    Arrays.fill(board, " ");

    // Boolean array to track whether each card is flipped parmenently
    boolean[] flipped = new boolean[cards.size()];
    int pairsFound = 0;

    System.out.println("Welcome to the memory game : ");

    // Game loop runs until all 4 pairs are found
    while (pairsFound < 4) {
      // Print current Board
      printBoard(board);

      // Ask user for the first card index
      int firstIndex = getCardIndex(sc, board, flipped, "Enter index of first card to flip: ");
      board[firstIndex] = cards.get(firstIndex); // reveal the card
      flipped[firstIndex] = true; // temporarily mark it as flipped
      printBoard(board);

      // Ask user for the first card index
      int secondIndex = getCardIndex(sc, board, flipped, "Enter index of second card to flip: ");
      board[secondIndex] = cards.get(secondIndex);
      flipped[secondIndex] = true; // reveal the card
      printBoard(board); // temporarily mark it as flipped

      // Check if the board cards match
      if (cards.get(firstIndex).equals(cards.get(secondIndex))) {
        System.out.println("You found a pair");
        pairsFound++; // increase pair count
        // The 'flipped' status remains true, so they stay revealed
      } else {
        // If not matched, hide them again
        System.out.println("Sorry those cards don't match.");
        board[firstIndex] = " ";
        board[secondIndex] = " ";
        flipped[firstIndex] = false;
        flipped[secondIndex] = false;
      }
    }

    // If all pairs are found
    System.out.println("Congratulations, you won!");
    sc.close();
  }

  // Method to get valid card index from the user
  public static int getCardIndex(Scanner sc, String[] board, boolean[] flipped, String prompt) {
    int index;
    while (true) {
      System.out.println(prompt);
      index = sc.nextInt();

      // Check for valid index
      if (index < 0 || index >= board.length) {
        System.out.println("Invlid index, try again");
      }
      // Check if the card is already flipped
      else if (flipped[index]) {
        System.out.println("Card already flipped, try again");
      }
      // Valid input
      else {
        break;
      }
    }
    return index;
  }

  // Mehtod to print the current state of the Board
  public static void printBoard(String[] board) {
    for (String value : board) {
      System.out.print("| " + value + " ");
    }
    System.out.println("|");
  }
}
