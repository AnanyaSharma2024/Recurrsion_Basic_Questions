package questionsRecurrsion;

public class q26 {
    public static void main(String[] args) {
        int n = 1234;
        int result = countZeros(n);
        System.out.println(result);
    }
    static int countZeros(int n) {
        // Base Case
        if (n == 0) {
            return 0;
        }
        int digit = n % 10; 
        int call = countZeros(n / 10);
        if(digit == 0){
            return call + 1;
        }
        return call;
    }
}
