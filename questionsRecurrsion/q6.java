package questionsRecurrsion;

public class q6 {
    
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        countDigits(number);
    }
    public static int countDigits(int n){
        // Base case
        if(n == 0 ){
            return 0;
        }
        int count = n / 10;
        return countDigits(count) + 1;    
    }
}
