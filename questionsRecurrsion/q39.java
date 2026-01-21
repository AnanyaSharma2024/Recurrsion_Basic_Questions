package questionsRecurrsion;

public class q39 {
    public static void main(String[] args) {
        String s = "code";
        int result = countConsonant(s, 0);
        System.out.println(result); // Output: 3
    }

    // Recursive method with index
    static int countConsonant(String s, int index) {
        // Base case: reached end of string
        if (index == s.length()) {
            return 0;
        }

        char currentChar = s.charAt(index);
        int countForRest = countConsonant(s, index + 1);

        if (isConsonant(currentChar)) {
            return 1 + countForRest;
        } else {
            return countForRest;
        }
    }

    // Method to check if a character is a consonant
    static boolean isConsonant(char c) {
        c = Character.toLowerCase(c);
        return (c >= 'a' && c <= 'z') && !(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u');
    }
}
