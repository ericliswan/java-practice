package answers;

public class Q05SwapTwoVariables {
    public static void main(String[] args) {
        int x = 3, y = 8;
        int temp = x;
        x = y;
        y = temp;
        System.out.println("x value: " + x + "\ny value: " + y);
    }
}
