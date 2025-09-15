package assignment1;
/*
 * Class: CMSC203 
 * Instructor:Madhvi Shah
 * Description: Our first major assignment revolving on the basic fundamentals of Java programming
 * Due: 09/D15/2025
 * Platform/compiler: ECLIPSE 
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Ralph Sintat
*/

import java.util.Scanner;
import java.util.Random;
import java.io.*;

public class ESPGame {
    public static void main(String[] args) {

        // colors are constants
        final String color_1 = "Black";
        final String color_2 = "White";
        final String color_3 = "Gray";
        final String color_4 = "Red";
        final String color_5 = "Blue";
        final String color_6 = "Green";
        final String color_7 = "Yellow";
        final String color_8 = "Purple";
        final String color_9 = "Pink";
        final String color_10 = "Orange";
        final String color_11 = "Brown";
        final String color_12 = "Cyan";
        final String color_13 = "Magenta";
        final String color_14 = "Gold";
        final String color_15 = "Silver";
        final String color_16 = "Beige";

        final int MAX_COLORS = 16;
        final int ROUNDS = 3;

        
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int correctGuesses = 0;

        // menu
        System.out.println("=== ESP Game ===");
        System.out.println("1. Show first 16 colors");
        System.out.println("2. Show first 10 colors");
        System.out.println("3. Show first 5 colors");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
        int choice = input.nextInt();
        input.nextLine(); // consume newline

        if (choice == 4) {
            System.out.println("Exiting program...");
            return;
        }

        System.out.println("\nChoose from these colors:");
        if (choice >= 1) {
            System.out.println(color_1);
            System.out.println(color_2);
            System.out.println(color_3);
            System.out.println(color_4);
            System.out.println(color_5);
        }
        if (choice == 2 || choice == 1) {
            System.out.println(color_6);
            System.out.println(color_7);
            System.out.println(color_8);
            System.out.println(color_9);
            System.out.println(color_10);
        }
        if (choice == 1) {
            System.out.println(color_11);
            System.out.println(color_12);
            System.out.println(color_13);
            System.out.println(color_14);
            System.out.println(color_15);
            System.out.println(color_16);
        }

        // ==== Determine number of colors to use ====
        int colorsToUse = 0;
        if (choice == 3) {
            colorsToUse = 5;
        } else if (choice == 2) {
            colorsToUse = 10;
        } else if (choice == 1) {
            colorsToUse = MAX_COLORS; // 16
        }

        // ESPGame Loop
        for (int round = 1; round <= ROUNDS; round++) {
            int randomNumber = rand.nextInt(colorsToUse) + 1;
            String selectedColor = "";

            switch (randomNumber) {
                case 1: selectedColor = color_1; break;
                case 2: selectedColor = color_2; break;
                case 3: selectedColor = color_3; break;
                case 4: selectedColor = color_4; break;
                case 5: selectedColor = color_5; break;
                case 6: selectedColor = color_6; break;
                case 7: selectedColor = color_7; break;
                case 8: selectedColor = color_8; break;
                case 9: selectedColor = color_9; break;
                case 10: selectedColor = color_10; break;
                case 11: selectedColor = color_11; break;
                case 12: selectedColor = color_12; break;
                case 13: selectedColor = color_13; break;
                case 14: selectedColor = color_14; break;
                case 15: selectedColor = color_15; break;
                case 16: selectedColor = color_16; break;
            }

            System.out.print("\nRound " + round + " - Guess the color: ");
            String userGuess = input.nextLine();

            System.out.println("I was thinking about: " + selectedColor);

            if (userGuess.equalsIgnoreCase(selectedColor)) {
                System.out.println("Nice guess! You got it right!");
                correctGuesses++;
            } else {
                System.out.println("Wrong guess. Better luck next round!");
            }
        }

        // ASK FOR NAME, DESCRIPTION, DUE DATE
        System.out.print("\nEnter your name: ");
        String userName = input.nextLine();

        System.out.print("Describe yourself: ");
        String userDesc = input.nextLine();

        System.out.print("Enter due date (MM/DD/YY): ");
        String dueDate = input.nextLine();

        // ==== OUTPUT RESULTS ====
        System.out.println("\n=== GAME OVER ===");
        System.out.println("You guessed " + correctGuesses + " out of " + ROUNDS + " correctly.");
        System.out.println("(Due date: " + dueDate + ")");
        System.out.println("User: " + userName);
        System.out.println("User Description: " + userDesc);

        // using try & catch to write the file
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("EspGameResults.txt"));
            writer.println("=== GAME OVER ===");
            writer.println("You guessed " + correctGuesses + " out of " + ROUNDS + " correctly.");
            writer.println("(Due Date: " + dueDate + ")");
            writer.println("Username: " + userName);
            writer.println("User Description: " + userDesc);
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        input.close();
    }
}
