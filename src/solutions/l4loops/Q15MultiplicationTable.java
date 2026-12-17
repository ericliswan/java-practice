package solutions.l4loops;

import java.util.Scanner;

public class Q15MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        for (int i = 0; i < 12; i++) {
            int multiplied = number * (i + 1);
            System.out.println(multiplied);
        }

    }
}