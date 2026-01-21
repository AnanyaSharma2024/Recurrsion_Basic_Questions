public class q36 {
    public static void main(String[] args) {
        int n[] = {1, 2, 2, 4, 5};
        printRev(n, n.length - 1); // start from last index
    }

    static void printRev(int[] arr, int index) {
        // Base case: if index < 0, stop recursion
        if (index < 0) {
            return;
        }

        System.out.println(arr[index]); // print current element
        printRev(arr, index - 1);       // move to previous index
    }
}
