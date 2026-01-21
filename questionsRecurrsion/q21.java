package questionsRecurrsion;

public class q21 {
    public static void main(String[] args) {
        int n = 6;
        System.out.println(checkPrime(n));
    }
    public static int checkPrime(int n){
        if (n == 2) return 1;
        if (n % 2 == 0) return 0;
        return checkPrime(n - 1);
    }
}
