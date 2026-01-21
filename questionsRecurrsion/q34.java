package questionsRecurrsion;

public class q34 {
    public static void main(String[] args) {
        int n[] = {1, 2, 2, 4, 5};
        int target = 2;
        int result = allIndexes(n, target, 0);
        System.out.println(result);
    }
    static int allIndexes(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return allIndexes(arr, target, index + 1);
    }
}
