package questionsRecurrsion;

public class q37 {
    public static void main(String[] args) {
        int  n = 492;
        int result = findSmallestDigit(n);
        System.out.println( result);
    }
    static int findSmallestDigit(int n) {
        // Base case: if n is a single digit, return n
        if (n < 10) {
            return n;
        }

        // Recursive case: get the last digit and compare with the smallest digit of the remaining number
        int lastDigit = n % 10;
        int smallestInRest = findSmallestDigit(n / 10);

        return Math.min(lastDigit, smallestInRest);
    }
}
