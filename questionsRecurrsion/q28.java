package questionsRecurrsion;

public class q28 {
    public static void main(String[] args) {
        int n = 1234;
        int result = decimalToBinary(n);
        System.out.println(result);
    }
    static int decimalToBinary(int n) {
        // Base Case
        if (n == 0) {
            return 0;
        }
        int bit = n % 2;
        int call = decimalToBinary(n / 2);
        return call * 10 + bit;
    }
}
