package questionsRecurrsion;

public class q29 {
    public static void main(String[] args) {
        String s = "nitin";
        boolean result = isPalindrome(s, 0, s.length() - 1);
        System.out.println(result);
    }
    static boolean isPalindrome(String s, int start, int end) {
        // Base Case
        if (start >= end) {
            return true;
        }
        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }
        return isPalindrome(s, start + 1, end - 1);
    }
}
