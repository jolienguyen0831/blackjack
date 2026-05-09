package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private static ArrayList<Player> players;
    private static final Scanner input = new Scanner(System.in);

    public Game() {
        Deck deck = new Deck();
        deck.shuffle();
        players = new ArrayList<>();
    }

    public void play() {

        System.out.print("How many players are there? ");
        int numberOfPlayers = input.nextInt();
        input.nextLine();
        getPlayerName(numberOfPlayers);
        Deck deck = new Deck();
        deck.shuffle();

        // deal 2 cards
        dealCards(deck);

        displayValueOfHand(deck);
        showWinner();

    }

    private static void showWinner() {
        int bestScore = 0;
        String winner = "";
        for (Player player : players) {
            int score = player.getHand().getValue();
            if (score <= 21 && score > bestScore) {
                bestScore = score;
                winner = player.getName();
            }
        }

        if (!winner.isEmpty()) {
            System.out.println(winner + " wins with "
                    + bestScore + " points!");
        } else {
            System.out.println("Everyone busted!");
        }
    }

    private static void displayValueOfHand(Deck deck) {
        for (Player player   : players) {

            System.out.println("\n" + player.getName() + "'s Turn");
            boolean playing = true;

            while (playing) {
                System.out.println(player.getName() + " has ");
                player.getHand().showHand();
                int value = player.getHand().getValue();
                System.out.println("Total value is: " + value);
                if (value > 21) {
                    System.out.println(player.getName() + " busted!");
                    break;
                }
                System.out.print("Hit or Stay? ");
                String choice = input.nextLine();

                if (choice.equalsIgnoreCase("hit")) {
                    Card newCard = deck.deal();
                    player.getHand().deal(newCard);
                    System.out.println("You drew: " + newCard);
                } else if (choice.equalsIgnoreCase("stay")) {
                    playing = false;
                    System.out.println(player.getName()
                            + " stays at " + value);
                }
            }
        }
    }

    private static void dealCards(Deck deck) {
        for (Player player: players) {
            for (int i = 0; i < 2; i++) {
                // get a card from the deck
                Card card = deck.deal();
                // deal that card to the hand
                player.getHand().deal(card);
            }
        }
    }

    private static void getPlayerName(int numberOfPlayers) {
        for (int i = 0; i < numberOfPlayers; i++) {
            System.out.print("Enter player " + (i + 1) + " name: ");
            String name = input.nextLine();
            players.add(new Player(name));        }
    }
}
