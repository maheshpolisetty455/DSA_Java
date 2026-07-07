package sorting;

public class SelectionSort {
    public static void main(String[] args){
        int[] nums = {8,6,5,3,1,9,4};
        selectSort(nums);

        for(int num : nums){
            System.out.print(num+" ");
        }
    }
    public static void selectSort(int[] nums){

        int n = nums.length;

        for(int i = 0; i< n-1;i++){
            int minIndex = i;

            for(int j = i+1; j<n; j++){//finding the minimum value of index
                if(nums[j] < nums[minIndex]){//second value is minimum
                    minIndex  = j;
                }
            }
            //swap
            int temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
        }
    }
}
