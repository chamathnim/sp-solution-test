import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Problem4 {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(50, 2, 1, 9);

        List<String> strList = new ArrayList<>();
        for (Integer n : nums) {
            strList.add(String.valueOf(n));
        }

        strList.sort((a, b) -> (b + a).compareTo(a + b));

        StringBuilder sb = new StringBuilder();
        for (String s : strList) {
            sb.append(s);
        }

        System.out.println("Largest number: " + sb);
    }
}
