package questionsRecurrsion;

public class q3 {
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        printSum(number);
    }
    public static int printSum(int n){
        // Base case
        if(n == 0 ){
            return 0;
        }
        return printSum(n - 1) + n;    
    }
}
