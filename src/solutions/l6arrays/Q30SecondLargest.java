package solutions.l6arrays;

public class Q30SecondLargest {
    public static void main(String[] args) {
        int[] array = {43, 1, 65, 2, 7, 24, 11, 6, 29, 19};

        int largest = array[0];
        int secondLargest = Integer.MIN_VALUE;

        // first find largest
        for (int n : array) {
            if (n > largest) {
                largest = n;
            }
        }

        for (int n : array) {
            if (n > secondLargest && n != largest) {
                secondLargest = n;
            }
        }

        System.out.println(secondLargest);
    }
}