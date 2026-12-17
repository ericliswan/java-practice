package solutions.l5strings;

import java.util.Scanner;

public class Q23CountVowels {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence = scanner.nextLine();
        scanner.close();

        String vowels = "AEIOUaeiou";

        int vowelCount = 0;

        for (int i = 0; i < sentence.length(); i++) {
            if (vowels.indexOf(sentence.charAt(i)) != -1) {
                vowelCount++;
            }
        }

        System.out.println(vowelCount);
    }
}