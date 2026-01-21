package questionsRecurrsion;

public class q35 {
    public static void main(String[] args) {
        int n[] = {1, 2, 2, 4, 5};
        int result = checkStrictlyINcreasing(n, 0);
        System.out.println(result);
    }

    static boolean checkStrictlyINcreasing(int[] arr, int index) {
        if (index == arr.length - 1) {
            return true;
        }
        if (arr[index] >= arr[index + 1]) {
            return false;
        }
        return checkStrictlyINcreasing(arr, index + 1);
    }
}