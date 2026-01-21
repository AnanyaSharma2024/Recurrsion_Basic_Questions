package questionsRecurrsion;

public class q38 {
    public static void main(String[] args) {
        int n = 1234;
        int result = findLargestDigit(n);
        System.out.println(result);
    }
    static int findLargestDigit(int n) {
        // Base case: if n is a single digit, return n
        if (n < 10) {
            return n;
        }

        // Recursive case: get the last digit and compare with the largest digit of the remaining number
        int lastDigit = n % 10;
        int largestInRest = findLargestDigit(n / 10);

        return Math.max(lastDigit, largestInRest);
    }
}
