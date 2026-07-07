package sorting;

public class InsertionSort {
    public static void main(String[] args){
        int[] arr = {8,6,5,3,1,9,4};

        insertSOet(arr);
        for(int num : arr){
            System.out.print(num+" ");
        }

    }
    public static void insertSOet(int[] arr){
        int n = arr.length;

        for(int i =1; i < n ; i++){

            int key = arr[i];
            int j = i-1;

            while(j>=0 && arr[j] > key){
                arr[j+1] =arr[j];
                j--;
            }
            arr[j+1] =key;
        }
    }
}
