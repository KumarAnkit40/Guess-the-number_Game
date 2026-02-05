package com.game;

import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int number = random.nextInt(10) + 1;
        int guess;

        System.out.println("Number Guessing Game");
        System.out.println("Guess number between 1 and 10");

        do {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess > number) {
                System.out.println("Too High!");
            } else if (guess < number) {
                System.out.println("Too Low!");
            } else {
                System.out.println("Correct! You won");
            }

        } while (guess != number);

        scanner.close();
    }
}
