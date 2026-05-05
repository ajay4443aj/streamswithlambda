import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        int [] arr1 = {1,5,3,5,6,6,9,2,4,5,10};
//
//        Map<Integer, Long> collect = Arrays.stream(arr1).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//        List<Integer> collect1 = collect.entrySet().stream().filter(entry -> entry.getValue() > 1).map(entry -> entry.getKey()).collect(Collectors.toList());
//
//
//        System.out.println(collect1);
//
//        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
//
//        List<String> result = names.stream()
//                .peek(n -> System.out.println("Before filter: " + n))
//                .filter(n -> n.length() > 3)
//                .peek(n -> System.out.println("After filter: " + n))
//                .collect(Collectors.toList());
//
//        System.out.println("Result: " + result);

        int input = 5;
        int pi = 0;
        for (int i = 1; i<=input; i++)
        {
            if (i%2==0)
            {
                pi+=-4/i;
            }
            else pi+=4/i;
        }
        System.out.println(pi);

    }
    }
