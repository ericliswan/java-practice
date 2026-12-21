package solutions.l6arrays;

public class Q28FindAnElement {
    public static void main(String[] args) {
        int[] array = {5, 2, 76, 34, 8, 12};

        int elementToFind = 8;
        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == elementToFind) {
                System.out.println("Element found at: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("-1");
        }
    }
}