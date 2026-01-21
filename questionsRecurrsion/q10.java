package Recurrsion.questionsRecurrsion;

public class q10 {
        public static void main(String[] args) {
        int a = 2;
        int b = 4;

        int result = power(a, b);
        System.out.println(result);
    }
    public static int power(int a, int b) {
        // Base case
        if (b == 0) {
            return 1;
        }
        // Recursive case
        return a * power(a, b - 1);
    }
}
