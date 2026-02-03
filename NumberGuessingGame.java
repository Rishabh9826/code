import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1
        int attempts = 0;

        System.out.println("🎯 Guess the number between 1 and 100!");

        while (userGuess != numberToGuess) {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess)
                System.out.println("Too low!");
            else if (userGuess > numberToGuess)
                System.out.println("Too high!");
            else
                System.out.println("🎉 Correct! You guessed it in " + attempts + " attempts!");
        }
        sc.close();
    }
}
