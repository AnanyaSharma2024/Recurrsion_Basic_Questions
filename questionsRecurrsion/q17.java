package questionsRecurrsion;

public class q17 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 4, 6};
        int target = 4;
        System.out.println(lastOccurance(arr, target, 0));
    }
    public static int lastOccurance(int[] arr, int target, int index){
        if(index == arr.length - 1){
            if(arr[index] == target){
                return index;
            }
            return -1;
        }
        int found = lastOccurance(arr, target, index + 1);
        if(found != -1){
            return found;
        }
        else{
            if(arr[index] == target){
                return index;
            }
            return -1;
        }
    }
}
