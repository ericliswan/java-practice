package solutions.l1basics;

public class Q05SwapTwoVariables {
    public static void main(String[] args) {
        int x = 3, y = 8;
        // int temp = x;
        //x = y;
        //y = temp;

        x = x + y; // now 11
        y = x - y; // now 3
        x = x - y; // now 8

        System.out.println("x value: " + x + "\ny value: " + y);
    }
}
