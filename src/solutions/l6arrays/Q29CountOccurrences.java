package solutions.l6arrays;

public class Q29CountOccurrences {
    public static void main(String[] args) {
        int[] array = {1, 6, 4, 45, 4, 27, 81, 15, 4, 1};
        int numToCount = 4;
        int count = 0;

//        for (int i = 0; i < array.length; i++) {
//            if (array[i] == numToCount) {
//                count++;
//            }
//        }

        // enhanced for loop aka for each loop version
        for (int i : array) {
            if (i == numToCount) {
                count++;
            }
        }

        System.out.println(numToCount + " appeared " + count + " times");
    }
}