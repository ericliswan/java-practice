package solutions.l4loops;

import java.util.Scanner;
import java.util.Random;

public class Q19GuessTheNumber {
    public static void main(String[] args) {
        int target = new Random().nextInt(100) + 1;

        Scanner scanner = new Scanner(System.in);
        int guesses = 0;

        while (true) {
            System.out.print("Guess the number: ");
            int number = scanner.nextInt();
            guesses += 1;
            if (number == target) {
                System.out.println("Correct in " + guesses + " number of guesses!");
                break;
            } else if (number < target) {
                System.out.println("Too low");
            } else {
                System.out.println("Too high");
            }
        }


        // do-while version
        int number;
        do {
            System.out.print("Guess the number: ");
            number = scanner.nextInt();
            guesses++;
            if (number < target) {
                System.out.println("Too low");
            } else if (number > target) {
                System.out.println("Too high");
            }
        } while (number != target);

        System.out.println("Correct in " + guesses + " guesses!");

    }
}