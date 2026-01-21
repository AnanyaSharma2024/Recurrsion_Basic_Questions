package Recurrsion.questionsRecurrsion;

public class q14 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(checkSorted(arr, 0));
    }
    public static int checkSorted(int n[], int index){
        if (index == n.length - 1) return 1;
        if (n[index] > n[index + 1]) return 0;
        return checkSorted(n, index + 1);
    }
}
