package questionsRecurrsion;

public class q31 {
    public static void main(String[] args) {
        String s = "cat";
        replace(s, "");
    }

    public static void replace(String s, String ans) {
        if (s.isEmpty()) {
            return;
        }
        char ch = s.charAt(0);
        if(ch == 'a'){
            replace(s.substring(1), ans + 'o');
        }
        else{
            replace(s.substring(1), ans + ch);
        }
    }
}


// public static String(String s) {
//     if (s.isEmpty()) {
//         return "";
//     }
//     char ch = s.charAt(0);
//     if (ch == 'a') {
//         return 'o' + replace(s.substring(1));
//     } else {
//         return ch + replace(s.substring(1));
//     }
// }