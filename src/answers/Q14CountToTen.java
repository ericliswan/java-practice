package answers;

public class Q14CountToTen {
    public static void main(String[] args) {
        System.out.println("for loop:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        System.out.println("while loop:");
        int i = 1;
        while (i <= 10) {
            System.out.println(i);
            i++;
        }
    }
}
