package questionsRecurrsion;

public class q22 {
    public static void main(String[] args) {
        int a = 12;
        int b = 18;
        int result = GCD(a, b);
        System.out.println(result);
    }
    static int GCD(int a, int b) {

    // Agar dono equal ho gaye → wahi GCD
    if (a == b) {
        return a;
    }

    // Agar a bada hai → a - b
    if (a > b) {
        return GCD(a - b, b);
    }

    // Agar b bada hai → b - a
    return GCD(a, b - a);
}

}
