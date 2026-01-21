package Recurrsion.questionsRecurrsion;

public class q12 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(minEle(arr, 0));
    }
    public static int minEle(int n[], int index){
        if (index == n.length - 1) return n[index];
        int min = minEle(n, index + 1);
        if(min > n[index]){
            return n[index];
        }
        else{
            return min;
        }
    }
}
