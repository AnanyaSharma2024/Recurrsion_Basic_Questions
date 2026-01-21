package questionsRecurrsion;

public class q25 {
    public static void main(String[] args) {
        int n = 5;
        int result = removeZero(n);
        System.out.println(result);
    }
    static int removeZero(int n) {
        int call = removeZero(n / 10);
        // Base Case
        if (n == 0) {
            return 0;
        }
        int digit = n % 10; 
        if(digit == 0){
            return call;
        }
        return call * 10 + digit;
    }
}
