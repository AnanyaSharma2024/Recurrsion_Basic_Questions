package Recurrsion.questionsRecurrsion;

import javaLectures._2darrays.revRow;

public class q8 {
    
    public static void main(String[] args) {
        int number = 543; // Example number to calculate factorial
        rev(number);
    }
    public static int rev(int n){
        // Base case
        if(n == 0 ){
            return 0;
        }
        int rem = n % 10;
        int rev = 0;
        rev = rev * 10 + rem;    
    }
}
