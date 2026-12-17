package solutions.l6arrays;

public class Q26ArrayStats {
    public static void main(String[] args) {
        int[] nums = {4, 8, 15, 16, 23, 42};
        int sum = 0;
        int average = 0;
        int min = nums[0];
        int max = nums[0];

        for (int n : nums) {
            sum += n;

            if (n > max) {
                max = n;
            }

            if (n < min) {
                min = n;
            }
        }

        average = sum/nums.length;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Min = " + min);
        System.out.println("Max = " + max);
    }
}
