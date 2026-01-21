package questionsRecurrsion;

public class q23 {
    public static void main(String[] args) {
        int a = 12;
        int b = 18;
        int result = LCM(a, b);
        System.out.println(result);
    }
    static int GCD(int a, int b) {

        // Agar dono equal ho gaye → wahi GCD
        if (a == b) {
            return a;
        }
        // Agar a bada hai toh a - b
        if (a > b) {
            return GCD(a - b, b);
        }
        // Agar b bada hai toh b - a
        return GCD(a, b - a);
    }
    
    static int LCM(int a, int b) {
        return (a * b) / GCD(a, b);
    }
}
