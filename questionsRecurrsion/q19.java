package questionsRecurrsion;

public class q19 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(counteven(arr, 0));
    }
    public static int counteven(int n[], int index){
        if (index == n.length) return 0;
        if (n[index] % 2 == 0) return 1 + counteven(n, index + 1);
        return counteven(n, index + 1);
    }
}
