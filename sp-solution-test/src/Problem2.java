import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Problem2 {
    public static void main(String[] args) {
        List<Character> list1 = Arrays.asList('a','b','c');

        List<Integer> list2 = Arrays.asList(1,2,3);

        System.out.println(combine(list1,list2));
    }

    public static List<Object> combine(List<Character> list1, List<Integer> list2){
        List<Object> newList = new ArrayList<>();
        for (int i = 0; i < list1.size(); i++) {
            newList.add(list1.get(i));
            newList.add(list2.get(i));
        }
        return newList;
    }
}
