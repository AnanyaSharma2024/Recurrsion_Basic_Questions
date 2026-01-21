package Recurrsion.questionsRecurrsion;

public class q11 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(maxEle(arr, 0));
    }
    public static int maxEle(int n[], int index){
        if (index == n.length - 1) return n[index];
        int max = maxEle(n, index + 1);
        if(max < n[index]){
            return n[index];
        }
        else{
            return max;
        }
    }
}
