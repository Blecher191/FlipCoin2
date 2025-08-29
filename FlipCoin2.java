package Personalproyects;

import java.util.Random;
import java.util.Scanner;

public class FlipCoin2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random flip = new Random();


        while (true) {
            System.out.println("\nWhat do you want to ask or decide?");

            String question = scanner.nextLine();

            String userGuess = "";

            while (true) {
                System.out.println("Choose head or tail:");
                userGuess = scanner.next().toLowerCase();

                // Corrected the condition to check for "head" or "tail".
                if (userGuess.equals("head") || userGuess.equals("tail")) {
                    break; // Exit the validation loop if input is valid.
                } else {
                    System.out.println("This input is invalid, please choose head or tail.");
                }
            }


            scanner.nextLine();


            int coin = flip.nextInt(2);
            String result = (coin == 0) ? "head" : "tail";

            System.out.println("The coin landed on: " + result + "!");


            if (userGuess.equals(result)) {
                System.out.println("You guessed right! It's meant to happen.");
            } else {
                System.out.println("You guessed wrong. Sorry, nothing is gonna happen.");
            }


            System.out.println("\nDo you want to play again? (yes/no)");
            String playAgain = scanner.nextLine().toLowerCase();


            if (!playAgain.equals("yes")) {
                System.out.println("Thanks for playing!");
                break; // Exit the main game loop.
            }
        }


        scanner.close();
    }
}