package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Player> players = new ArrayList<>();
    public static void main(String[] args) {

        System.out.print("How many players are there? ");
        int numberOfPlayers = input.nextInt();
        input.nextLine();
        for (int i = 0; i < numberOfPlayers; i++) {
            System.out.print("Enter player " + (i + 1) + " name: ");
            String name = input.nextLine();
            players.add(new Player(name));
        }
        Deck deck = new Deck();
        deck.shuffle();
        // deal 2 cards
        for (Player player:players) {
            for (int i = 0; i < 2; i++) {
                // get a card from the deck
                Card card = deck.deal();
                // deal that card to the hand
                player.getHand().deal(card);
            }
        }

        for (Player player:players) {
            System.out.println("Hand of " + player.getName() + " is worth " + player.getHand().getValue());
        }
        int bestScore = 0;
        String winner = "";
        for (Player player:players) {
            int score = player.getHand().getValue();
            if (score <= 21 && score > bestScore) {
                bestScore = score;
                winner = player.getName();
            }
        }
        System.out.println(winner + " wins!");


    }
}
