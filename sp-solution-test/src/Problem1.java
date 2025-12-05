import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Problem1 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4,2,9,5);

        System.out.println("Sum of the Numbers " + sumUsingForLoop(list));
        System.out.println("Sum of the Numbers " + sumUsingWhileLoop(list));
        System.out.println("Sum of the Numbers " + sumUsingRecursion(list, 0));

    }

    public static int sumUsingForLoop(List<Integer> list){
        int sum = 0;
        for (int i : list){
            sum = sum + i;
        }
        return sum;
    }

    public static int sumUsingWhileLoop(List<Integer> list){
        int sum = 0;
        int i = 0;
        while (i < list.size()){
            sum = sum + list.get(i);
            i++;
        }
        return sum;
    }

    public static int sumUsingRecursion(List<Integer> list, int index){
        int sum = 0;
        if (index < list.size()) {
            sum = list.get(index) + sumUsingRecursion(list, index + 1);
        }
        return sum;

    }
}

//public class Main {
//    public static int sum(int[] arr, int index) {
//        if (index == arr.length) {
//            return 0; // base case
//        }
//
//        return arr[index] + sum(arr, index + 1); // recursive step
//    }
//
//    public static void main(String[] args) {
//        int[] nums = {2, 5, 9};
//        System.out.println(sum(nums, 0)); // prints 16
//    }
//}
