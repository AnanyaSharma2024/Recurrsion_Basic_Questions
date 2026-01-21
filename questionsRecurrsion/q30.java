package questionsRecurrsion;

public class q30 {
    public static void main(String[] args) {
        String s = "ananya";
        int result = lengthOfString(s, 0); // start index = 0
        System.out.println(result);
    }

    static int lengthOfString(String s, int idx) {
        // Base case: agar index string ke length tak pahunch gaya
        if (idx == s.length()) {
            return 0;
        }

        // Count 1 for current char + rest
        return 1 + lengthOfString(s, idx + 1);
    }
}
