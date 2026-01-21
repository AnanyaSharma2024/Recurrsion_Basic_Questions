package questionsRecurrsion;

public class q40 {
    public static void main(String[] args) {
        String s = "xoxo";
        int result = removeX(s, 0);
        System.out.println(result);
    }
    static int removeX(String s, int index) {
        // Base case: reached end of string
        if (index == s.length()) {
            return 0;
        }

        char currentChar = s.charAt(index);
        int countForRest = removeX(s, index + 1);

        if (currentChar == 'x' || currentChar == 'X') {
            return 1 + countForRest;
        } else {
            return countForRest;
        }
    }
}
