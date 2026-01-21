package questionsRecurrsion;

public class q27 {
    public static void main(String[] args) {
        int n = 1234;
        int result = digitalRoot(n);
        System.out.println(result);
    }
    static int digitalRoot(int n) {
        // Base Case
        if (n < 10) {
            return n;
        }
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }
        return digitalRoot(sum);
    }
}
