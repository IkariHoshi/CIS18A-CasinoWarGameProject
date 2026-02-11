/*
    Earvin Paras
    CIS18A Course Project
    Casino War Game - Option 3
*/

import java.util.*;
import java.io.*;

//Define rules for the game
interface GameRules {
    String determineWinner(Card playerCard, Card dealerCard);
}

// Initiate card class
class Card {
    private String suit;
    private int value;
    private String name;

    public Card(String suit, int value, String name) {
        this.suit = suit;
        this.value = value;
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public String toString() {
        return name + " of " + suit;
    }
}

// deck class
class Deck {
    private ArrayList<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] names = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};

        for (String suit : suits) {
            for(int i = 0; i<names.length; i++) {
                cards.add(new Card(suit, i + 2, names[i]));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card dealCard() {
        return cards.remove(0);
    }
}

// class for Player
class Player {
    private double balance;

    public Player(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void win(double amount) {
        balance += amount;
    }

    public void lose(double amount) {
        balance -= amount;
    }
}

// class for the game to store the game rules
class WarGame implements GameRules {
    public String determineWinner(Card playerCard, Card dealerCard) {
        if (playerCard.getValue() > dealerCard.getValue())
            return "PLAYER";
        else if (dealerCard.getValue() > playerCard.getValue())
            return "DEALER";
        else
            return "WAR";
    }
}

// main class
public class CasinoWarGame {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        Deck deck = new Deck();
        deck.shuffle();
        WarGame game = new WarGame();

        FileWriter writer = new FileWriter("war_game_results.txt");

        System.out.println("Enter starting balance: $");
        double balance = input.nextDouble();
        Player player = new Player(balance);

        boolean playing = true;

        while(playing && player.getBalance() > 0) {
            System.out.println("\n1. Play Round");
            System.out.println("\n2. End Round");
            System.out.println("Choose an option: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter wager: $");
                    double wager = input.nextDouble();

                    if (wager > player.getBalance()) {
                        System.out.println("Insufficient funds.");
                        break;
                    }

                    Card playerCard = deck.dealCard();
                    Card dealerCard = deck.dealCard();

                    System.out.println("Player card: " + playerCard);
                    System.out.println("Dealer card: " + dealerCard);

                    String result = game.determineWinner(playerCard, dealerCard);

                    if(result.equals("PLAYER")) {
                        player.win(wager);
                        System.out.println("You Win!!!");
                        writer.write("Win: +$" + wager + "\n");
                    } else if(result.equals("DEALER")) {
                        player.lose(wager);
                        System.out.println("You Lose...");
                        writer.write("War: Tie\n");
                    }

                    System.out.println("Current balance: $" + player.getBalance());
                    break;

                case 2:
                    playing = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }

        writer.write("Final balanec: $" + player.getBalance());
        writer.close();

        System.out.println("\n Game over...");
        System.out.println("Final Cashout: $" + player.getBalance());
    }
}