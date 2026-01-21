package questionsRecurrsion;

public class q20 {
    public static void main(String[] args) {
        String s = "Ananya Sharma";
        System.out.println(countVowels(s, 0));
    }
    public static int countVowels(String s, int index){
        s = s.toLowerCase();
        if (index == s.length()) return 0;
        char c = s.charAt(index);
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') return 1 + countVowels(s, index + 1);
        return countVowels(s, index + 1);
    }
}
