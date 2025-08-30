import java.util.Scanner;
import java.util.Random;

public class Number_Game {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int roundsPlayed = 0;

        System.out.println("=====================================");
        System.out.println(" Welcome to the Number Guessing Game! ");
        System.out.println("=====================================");

        boolean playAgain = true;
        while (playAgain) {
            roundsPlayed++;

            // Generate a random number between 1 and 100
            int numberToGuess = random.nextInt(100) + 1;
            int maxAttempts = 10;
            int attemptsTaken = 0;
            boolean hasGuessedCorrectly = false;

            System.out.println("\n---  Round " + roundsPlayed + " ---");
            System.out.println(" I've picked a number between 1 and 100.");
            System.out.println(" You have " + maxAttempts + " attempts. Good luck!");

            // Loop for the user's guesses
            while (attemptsTaken < maxAttempts && !hasGuessedCorrectly) {
                System.out.print("\n Enter your guess: ");

                // Validate user input
                if (scanner.hasNextInt()) {
                    int userGuess = scanner.nextInt();
                    attemptsTaken++;

                    if (userGuess < 1 || userGuess > 100) {
                        System.out.println(" Out of range! Pick a number between 1 and 100.");
                    } else if (userGuess < numberToGuess) {
                        System.out.println(" Too low! Attempts left: " + (maxAttempts - attemptsTaken));
                    } else if (userGuess > numberToGuess) {
                        System.out.println("Too high! Attempts left: " + (maxAttempts - attemptsTaken));
                    } else {
                        System.out.println("\n BOOM! You guessed it in " + attemptsTaken + " attempts!");
                        int roundScore = (maxAttempts - attemptsTaken + 1) * 10;

                        // Bonus for first try
                        if (attemptsTaken == 1) {
                            System.out.println(" Incredible! First try bonus +50 points!");
                            roundScore += 50;
                        }

                        totalScore += roundScore;
                        hasGuessedCorrectly = true;
                    }
                } else {
                    System.out.println(" Invalid input! Please enter a number.");
                    scanner.next(); // clear invalid input
                }
            }

            // If the user runs out of attempts
            if (!hasGuessedCorrectly) {
                System.out.println("\n Oh no! You're out of attempts.");
                System.out.println(" The correct number was: " + numberToGuess);
            }

            // Display scoreboard
            System.out.println("\n --- Scoreboard ---");
            System.out.println("Rounds Played: " + roundsPlayed);
            System.out.println("Total Score : " + totalScore);
            System.out.println("-----------------------");

            // Ask the user if they want to play another round
            System.out.print("\n Do you want to play another round? (yes/no): ");
            String playChoice = scanner.next();
            playAgain = playChoice.equalsIgnoreCase("yes");
        }

        System.out.println("\n=====================================");
        System.out.println(" GAME OVER ");
        System.out.println("Rounds Played: " + roundsPlayed);
        System.out.println("Final Score : " + totalScore);
        System.out.println("Thanks for playing!  Goodbye ");
        System.out.println("=====================================");

        scanner.close();
    }
}