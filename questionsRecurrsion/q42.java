package questionsRecurrsion;

public class q42 {
    public static void main(String[] args) {
        String s = "1234";
        System.out.println(checkIfAllDigits(s, 0));
    }
    static boolean checkIfAllDigits(String s, int index) {
        if (index == s.length()) {
            return true;
        }
        char ch = s.charAt(index);
        if (ch < '0' || ch > '9') {
            return false;
        }
        return checkIfAllDigits(s, index + 1);
    }
}
