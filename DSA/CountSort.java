package DSA;

public class CountSort {


    public static void countSort(int[] arr){
        if(arr == null || arr.length < 0){
            return;
        }

        int max = arr[0];

        for (int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        System.out.println(max);
    }
    
    public static void main(String[] args){
        int[] arr = {3,1,5,2,2,8,3};
        countSort(arr);
    }
}
