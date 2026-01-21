package Recurrsion.questionsRecurrsion;

public class q13 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(sumArray(arr, 0));
    }
    public static int sumArray(int n[], int index){
        if (index == n.length - 1) return n[index];
        return n[index] + sumArray(n, index + 1);
    }
}
