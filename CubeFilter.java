import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;


public class CubeFilter {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2, 3, 4, 5);

        List<Integer> result = list.stream()
            .map(n -> n * n * n)
            .filter(n -> n > 50)
            .collect(Collectors.toList());

        System.out.println(result); // printing the results and the values
    }
}