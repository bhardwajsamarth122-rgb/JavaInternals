package Stream.streamFunction;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateFunctions {
    public static void main(String[] args) {
        // Stream is a pipeline, a single shot block of code !
        List<Integer> list = new ArrayList<>(
                List.of(11,3,13,1,34)
        );
        list.stream()
                .mapToInt(x -> x.intValue())
                .filter(x -> x > 10)
//                .filter(x-> x % 2 == 0) // predicate functional interface
               .peek(System.out::println)
                .map(x -> x * 2) // function functional interface
                .sorted() // StateFul (saare element dekhkr hi kaam karega)
                .distinct() // keep unique values // it is also Stateful
                .skip(1) // list -> (22, 26, 68) iska first element skip ho raha hai !
                .forEach(System.out::println);// consumer functional interface

        System.out.println("<------------------- List2 ------------------>");

        List<List<Integer>> list2 = List.of(
                List.of(1,2),
                List.of(3,4)
        );

        // FlatMap flat the list of list -> simple list
        list2.stream()
                .flatMap(x -> x.stream())
                .map(x -> x * 2)
                .forEach(System.out::println);

        System.out.println("<-------------- Infinite Stream -------------------->");

        Stream.iterate(1, x -> x + 1)
                .limit(10)
                .skip(5) // skip number from --> "seed to given no."
                .forEach(System.out::println);
    }
}

// filter()
// map()
// flatMap() --> flattening operation
// sorted() --> stateful
// distinct() --> keep unique values
// limit() , skip()
// peek() --> helps in debugging
// mapToInt() --> IntStream
//mapToDouble() --> doubleStream
