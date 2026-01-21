package questionsRecurrsion;

public class q5 {
    
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        sumOfDigits(number);
    }
    public static int sumOfDigits(int n){
        // Base case
        if(n == 0 ){
            return 0;
        }
        int sum = n % 10;
        n = n / 10;
        return sum + sumOfDigits(n);
    }
}
