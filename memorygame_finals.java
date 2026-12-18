import java.util.*;

class Main {

  static String[] cards = {"A","A","B","B","C","C","D","D","E","E","F","F","G","G","H","H"};
  static boolean[] matched = new boolean[16]; 
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    int pairsFound = 0;
    int moves = 0;

    // mix up the cards
    Collections.shuffle(Arrays.asList(cards));

    System.out.println("=== MEMORY GAME ===");
    System.out.println("Find all 8 pairs. Cards are numbered 1 to 16.");

    while (pairsFound < 8) {

      showBoard(-1, -1);

      int first = pickCard(sc, -1);
      showBoard(first, -1);

      int second = pickCard(sc, first);
      showBoard(first, second);

      moves = moves + 1;

      if (cards[first].equals(cards[second])) {
        System.out.println("Match!");
        matched[first] = true;
        matched[second] = true;
        pairsFound = pairsFound + 1;
      } else {
        System.out.println("No match, try again.");
      }

      System.out.print("Type anything and press Enter to continue: ");
      sc.next();
      for (int i = 0; i < 30; i++) {
        System.out.println();
      }
    }

    System.out.println("You win! You found all pairs in " + moves + " moves.");
  }

  static int pickCard(Scanner sc, int other) {
    int number = 0;

    while (true) {
      System.out.print("Pick a card (1-16): ");
      number = sc.nextInt();
      int index = number - 1;   // arrays start at 0, so card 1 is index 0

      if (number < 1 || number > 16) {
        System.out.println("Please type a number from 1 to 16.");
      } else if (matched[index]) {
        System.out.println("That card is already matched.");
      } else if (index == other) {
        System.out.println("You already picked that card.");
      } else {
        return index;   // good pick
      }
    }
  }

  static void showBoard(int pick1, int pick2) {
    System.out.println();

    for (int i = 0; i < 16; i++) {
      boolean showLetter = matched[i] || i == pick1 || i == pick2;

      if (showLetter) {
        System.out.print("[ " + cards[i] + "] ");
      } else if (i + 1 < 10) {
        System.out.print("[ " + (i + 1) + "] ");
      } else {
        System.out.print("[" + (i + 1) + "] ");
      }

      if ((i + 1) % 4 == 0) {
        System.out.println();
      }
    }

    System.out.println();
  }
}