package solutions.l2userinput;

import java.util.Scanner;

public class Q08AgeInDays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How old are you: ");
        int age = scanner.nextInt();

        int ageInDays = 365 * age;

        System.out.println("You've been alive for roughly " + ageInDays + " days");
    }
}
