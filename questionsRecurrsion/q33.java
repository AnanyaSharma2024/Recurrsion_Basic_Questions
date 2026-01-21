package questionsRecurrsion;

public class q33 {
    public static void main(String[] args) {
        String s = "i love you";
        String result = countWords(s);
        System.out.println(result);
    }
    static String countWords(String s) {
        if (s.length() == 0) {
            return "0";
        }
    }
}
