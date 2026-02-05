//6.Create a List<String> containing employee names.
//        Use lambda expressions to: -
//        Print all names.
//        Filter names starting with letter ‘A’
//        Sort the names alphabetically

import java.util.Arrays;
import java.util.List;

public class LambdaExpressionSample{

    public static void main(String[] args){

        List<String> names = Arrays.asList(
                "Vinoothna", "Ahya", "Devi", "Vindhya");

        System.out.println("All names:");
        names.forEach(name -> System.out.println(name));

        System.out.println("\nNames starting with 'A':");
        names.stream()
                .filter(n -> n.startsWith("A"))
                .forEach(System.out::println);
    }
}