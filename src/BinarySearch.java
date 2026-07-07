public class BinarySearch {
    public static void main(String[] args) {

        int[] arr = {2,4,6,8,10,12,14,16,18};
        int target = 2;
        int index = binarySearch(arr, target);

        if(index != -1){
            System.out.println("Elements found at "+index);
        }else{
            System.out.println("Elememt not found");
        }

    }
    public static int binarySearch(int[] arr, int target){
        int left =0;
        int right = arr.length-1;
        int step =0;

        while(left <= right){
            step++;
            int mid = left+(right-left)/2;
            if(arr[mid] == target){
                System.out.println("Step: "+step);
                return mid;
            }else if(arr[mid] < target){
                left = mid+1;
            }else{
                right = mid -1;
            }
        }
        return -1;
    }
}
