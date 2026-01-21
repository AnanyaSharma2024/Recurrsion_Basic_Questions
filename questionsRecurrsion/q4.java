package questionsRecurrsion;

public class q4 {
    
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        fact(number);
    }
    public static int fact(int n){
        // Base case
        if(n == 0 ){
            return 1;
        }
        return fact(n - 1) * n;    
    }
}
