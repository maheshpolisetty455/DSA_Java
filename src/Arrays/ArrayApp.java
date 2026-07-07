package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayApp {
    public static void main(String[] args){
        int[] numbers = {10,20,30,40,50};//Fixed size
        System.out.println("Length Array: "+numbers.length);

        numbers[1] = 60;
        System.out.println(Arrays.toString(numbers));
        System.out.println("First element: "+numbers[0]);
        System.out.println("Last element: "+numbers[numbers.length-1]);

        //Dynanic arrays
        ArrayList list = new ArrayList<>();
        list.add(10);
        list.add(20);//list grows automatically
        System.out.println(list);
    }
}
