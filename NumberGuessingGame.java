
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain;

        System.out.println("Welcome to Number Guessing Game!");

        do {
            int number = random.nextInt(100) + 1;
            int guess;
            int attempts = 0;
            int maxAttempts = 7;

            System.out.println("\nGuess a number between 1 and 100");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Congratulations! Correct guess!");
                    score++;
                    break;
                }
                else if (guess < number) {
                    System.out.println("Too Low! Try again.");
                }
                else {
                    System.out.println("Too High! Try again.");
                }

                System.out.println("Attempts left: " +
                        (maxAttempts - attempts));
            }

            if (attempts == maxAttempts) {
                System.out.println("Game Over!");
                System.out.println("The correct number was: " + number);
            }

            System.out.println("Your score: " + score);

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\nFinal Score: " + score);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}