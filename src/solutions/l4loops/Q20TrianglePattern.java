package solutions.l4loops;

import java.util.Scanner;

public class Q20TrianglePattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            String output = "*";
            System.out.println(output.repeat(i));
        }
    }
}