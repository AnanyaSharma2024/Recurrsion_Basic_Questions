package questionsRecurrsion;

public class q7 {
    
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        proDigits(number);
    }
    public static int proDigits(int n){
        // Base case
        if(n == 0 ){
            return 1;
        }
        int pro = n % 10;
        n = n / 10;
        return pro * proDigits(n);    
    }
}
