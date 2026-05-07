package com.pluralsight;

import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("How many players are there? ");
        int numberOfPlayers = input.nextInt();
        input.nextLine();
        String[] playerNames = new String[numberOfPlayers];
        Hand[] hands = new Hand[numberOfPlayers];
        for (int i = 0; i < numberOfPlayers; i++) {
            System.out.print("Enter player " + (i + 1) + " name: ");
            playerNames[i] = input.nextLine();
            hands[i] = new Hand();

        }
        Deck deck = new Deck();
        deck.shuffle();
        // deal 2 cards
        for (int i = 0; i < numberOfPlayers; i++) {
            for (int j = 0; j < 2; j++) {
                // get a card from the deck
                Card card = deck.deal();
                // deal that card to the hand
                hands[i].deal(card);
            }
        }
        for (int i = 0; i < numberOfPlayers; i++) {
            System.out.println("Hand of " + playerNames[i] + " is worth " + hands[i].getValue());
        }
        int bestScore = 0;
        String winner = "";
        for (int i = 0; i < numberOfPlayers; i++) {
            int score = hands[i].getValue();
            if (score <= 21 && score > bestScore) {
                bestScore = score;
                winner = playerNames[i];
            }
        }
        System.out.println(winner + " wins!");


    }
}
