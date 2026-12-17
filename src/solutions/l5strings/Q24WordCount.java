package solutions.l5strings;

import java.util.Scanner;

public class Q24WordCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence = scanner.nextLine();
        scanner.close();

        int wordCount = sentence.split(" ").length;
        System.out.println(wordCount);
    }
}
