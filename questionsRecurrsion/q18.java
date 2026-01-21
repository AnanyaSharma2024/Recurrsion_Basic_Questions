package questionsRecurrsion;

public class q18 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(printArrElements(arr, 0));
    }
    public static int printArrElements(int n[], int index){
        if (index == n.length) return 0;
        System.out.println(n[index]);
        return printArrElements(n, index + 1);
    }
}
