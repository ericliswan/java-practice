package solutions.l6arrays;

import java.util.Arrays;

public class Q27ReverseAnArray {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6};

        for (int i = 0; i < (array.length / 2); i++) {
            int temp = array[i];
            int complementIndex = (array.length - 1) - i;

            array[i] = array[complementIndex];
            array[complementIndex] = temp;
        }

        System.out.println(Arrays.toString(array));
    }
}