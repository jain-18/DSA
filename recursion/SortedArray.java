package recursion;

public class SortedArray {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5,6};
        System.out.println(isSorted(arr));
    }

    private static boolean isSorted(int[] arr) {
        return helper(arr,0);
    }

    public static boolean helper(int[] arr, int index){
        if(index+1 == arr.length){
            return  true;
        }
        return arr[index] <= arr[index+1] && helper(arr, index+1);

    }


}
