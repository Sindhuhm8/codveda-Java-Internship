import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    // Method to play one round of the game
    public static void playGame(Scanner scanner, Random random) {
        // Choose difficulty
        int attempts;
        while (true) {
            System.out.println("\nChoose difficulty: (1) Easy (10 attempts) | (2) Hard (5 attempts)");
            System.out.print("Enter 1 or 2: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter 1 or 2.");
                scanner.next(); // clear invalid input
                continue;
            }
            int choice = scanner.nextInt();
            if (choice == 1) {
                attempts = 10;
                break;
            } else if (choice == 2) {
                attempts = 5;
                break;
            } else {
                System.out.println("Please enter either 1 or 2.");
            }
        }

        int numberToGuess = random.nextInt(100) + 1; // range 1–100
        boolean guessed = false;

        System.out.println("\nGuess the number between 1 and 100. You have " + attempts + " attempts.");

        while (attempts > 0 && !guessed) {
            System.out.print("Enter your guess: ");

            // Handle invalid input
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear invalid input
                continue;
            }

            int guess = scanner.nextInt();

            if (guess == numberToGuess) {
                System.out.println("Congratulations! You guessed the number!");
                guessed = true;
            } else if (guess > numberToGuess) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }

            attempts--;
            if (!guessed && attempts > 0) {
                System.out.println("You have " + attempts + " attempts left.");
            }
        }

        if (!guessed) {
            System.out.println("Sorry, you're out of attempts. The number was: " + numberToGuess);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Welcome to Number Guessing Game!");

        boolean playAgain = true;
        while (playAgain) {
            playGame(scanner, random);

            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = scanner.next().trim().toLowerCase();

            if (!response.equals("yes") && !response.equals("y")) {
                playAgain = false;
                System.out.println("Thanks for playing! Goodbye!");
            }
        }

        scanner.close();
    }
}
