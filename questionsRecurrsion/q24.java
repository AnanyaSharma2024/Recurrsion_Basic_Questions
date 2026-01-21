package questionsRecurrsion;

public class q24 {
    public static void main(String[] args) {
        int n = 5;
        int result = sumOfEven(n);
        System.out.println(result);
    }
    static int sumOfEven(int n) {
        if(n == 0){
            return 0;
        }
        if(n % 2 == 0){
            return n + sumOfEven(n - 1);
        }
        return sumOfEven(n - 1);
    }
}
