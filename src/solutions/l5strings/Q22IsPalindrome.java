package solutions.l5strings;

import java.util.Scanner;

public class Q22IsPalindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String word = scanner.next();
        scanner.close();

        StringBuilder result = new StringBuilder();

        for (int i = word.length() - 1; i >= 0; i--) {
            result.append(word.charAt(i));
        }

        String stringResult = result.toString();

        if (word.equalsIgnoreCase(stringResult)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

    }
}