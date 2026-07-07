package sorting;

public class Recursion {
    public static void main(String[] args){
        int n = 5;
        recursion(n);
    }
    public static void recursion(int n ){
//        int i =0;
        System.out.println("Printing Recursion: "+n);
        if(n >0) {
            recursion(n - 1);
        }
    }
}
