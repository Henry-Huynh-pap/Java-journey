import java.util.*;

class Main{
    public static void main(String[] args){
        int a [] = {5,8,3,2,6};

        Arrays.sort(a);
        System.out.println(Arrays.toString(a));

        Integer [] b = {7,9,3,2,5,1};
        Arrays.sort(b, Collections.reverseOrder());
        System.out.println(Arrays.toString(b));
    }
}