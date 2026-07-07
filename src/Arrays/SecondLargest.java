package Arrays;

public class SecondLargest {
    public static void main(String[] args){
        int[] arr = {7,8,6,0,4,9,3};

        int large = arr[0];
        int secondLarge = arr[0];

        for(int num : arr){
            if(num>large){
                secondLarge = large;
                large = num;
            }else if(num>secondLarge && num!= large){
                secondLarge = num;
            }
        }
        System.out.println("Large: "+large);
        System.out.println("Second Large: "+secondLarge);
    }
}
