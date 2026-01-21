package Recurrsion.questionsRecurrsion;

public class q15 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int key = 3;
        System.out.println(countEleOcc(arr, key, 0));
    }
    public static int countEleOcc(int n[], int key, int index){
        if (index == n.length) return 0;
        if (n[index] == key) return 1 + countEleOcc(n, key, index + 1);
        return countEleOcc(n, key, index + 1);
    }
}
