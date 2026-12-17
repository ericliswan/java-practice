package solutions.l2userinput;

import java.util.Scanner;

public class Q07AreaOfRectangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter height: ");
        double height = scanner.nextDouble();

        System.out.print("Enter width: ");
        double width = scanner.nextDouble();

        double area = height * width;
        double perimeter = (2 * height) + (2 * width);
        System.out.println("The rectangle's area is " + area + " units squared");
        System.out.println("The rectangle's perimeter is " + perimeter + " units");
    }
}
