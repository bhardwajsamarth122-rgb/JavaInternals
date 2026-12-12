package Stream.streamFunction;

import java.util.*;
import java.util.stream.Collectors;

public class TerminalOperation {
    public static void main(String[] args) {
        List<Integer> list =  new ArrayList<>(
                List.of(1,13, 11,9, 39, 40)
        );
        list.stream().map(x -> x + 2).forEach(System.out::println);

        System.out.println("<------------- list 2 ------------------>");

        List<Integer> list2 = list.stream().map(x -> x + 1).toList(); // immutable
        list2.stream().forEach(System.out::println);

//        list2.add(12); // because it is immutable

        System.out.println("<------------- change ------------------>");
        // Mutable
        List<Integer> list3 = list.stream()
                .map(x -> x + 3)
                .collect(Collectors.toList());
        list3.add(15);
        for (int val : list3) {
            System.out.println(val);
        }

        System.out.println("<------------- change ------------------>");

        Optional<Integer> sum = list.stream().reduce((a, b) -> a + b);
        int intSum = list.stream().reduce(0, (a,b) -> a+b);
        // List.of(1,13, 11,9)
        System.out.println(sum.get());
        System.out.println(intSum);

        System.out.println("<------------- Sum of array ------------------>");

        int[] array = {10,20,30};
        int Sum = Arrays.stream(array).sum();
        System.out.println(sum);

        System.out.println("<------------- count of number > 10 ------------------>");

        long count = list.stream().filter(x -> x > 10).count();

        System.out.println(count);

        System.out.println("<------------- max, min ------------------>");
        int max = list.stream().mapToInt(Integer::intValue)
                .max().orElseThrow(() -> new RuntimeException("list is empty"));

        int min = list.stream().mapToInt(x -> x)
                        .min().orElseThrow(() -> new RuntimeException("list is empty"));

        System.out.println("Max : " + max + "\n" + "Min : " + min);

        System.out.println("<-------------- Even and Greater than 39 -------------->");

        boolean isPossible = list.stream().filter(x -> x > 30)
                .anyMatch(x -> x % 2 == 0);

        System.out.println(isPossible);

        System.out.println("<-------------- Even and Greater than 40 -------------->");
        boolean isPossible2 = list.stream().filter(x -> x > 40)
                .anyMatch(x -> x % 2 == 0);
        System.out.println(isPossible2);

        System.out.println("<----------------- Average of List --------------------->");

        double avg = list.stream().mapToDouble(d -> d).average().orElseThrow(
                () -> new RuntimeException("List is Empty")
        );

        System.out.println("Average : " + avg);

        System.out.println("<----------------- Collects ----------------->");

        System.out.println("<----------------- Map ----------------->");


        Map<Integer , Integer> square  = list.stream().collect(Collectors.toMap(x-> x , x -> x * x));
        square .forEach((key, value) -> System.out.println("Key : " + key + " :: " + "Value : " + value));

        System.out.println("<----------------- Set ----------------->");

        Set<Integer> set = list.stream().collect(Collectors.toSet());
        set.stream().forEach(x -> System.out.println(x));


    }
}

// Collecting Result
// 1. tolist()
// 2. collect()

// Reducing Result
// reduce(), --> combine stream in single value
// sum(),
// max(),
// min(),
// average(),
// count()

// Searching Result
// findFirst(),
// findArray(),
// anyMatch(),
// allMatch(),
// noneMatch()

// Iteration Result
// forEach(),
// forEachOrdered() // Works with parallel operations, to get them in order