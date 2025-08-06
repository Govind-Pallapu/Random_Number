package com.miniprojects;

import java.util.Random;
import java.util.Scanner;

public class RandomNumber {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        // Generate a random number between 1 and 100
        int randomNumber = random.nextInt(100) + 1;
        int chances = 3; // User has 3 chances
        boolean isWin = false;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have chosen a number between 1 and 100. You have 3 chances to guess it.");

        // Loop for 3 chances
        for (int i = 1; i <= chances; i++) {
            System.out.print("Enter your guess (" + i + "/" + chances + "): ");
            int userGuess = scanner.nextInt();

            if (userGuess == randomNumber) {
                System.out.println("Congratulations! You guessed the number. You win!");
                isWin = true;
                break;
            } else if (userGuess < randomNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }
        }

        if (!isWin) {
            System.out.println("Sorry, you've used all your chances. You lose!");
            System.out.println("The correct number was: " + randomNumber);
        }

        scanner.close();
	}

}
