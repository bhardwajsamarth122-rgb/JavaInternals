package Stream.Example2;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Demo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(
                List.of(2,4,5,12,7)
        );

        Stream<Integer> s1 = list.stream();
        s1 = s1.filter(x-> x > 10);
        s1 = s1.map(x -> x * 2);
        s1.forEach(System.out::println);

        System.out.println("------------------------");

        list.stream().filter(x ->  x > 3)
                .map(x -> x * x)
                .forEach(System.out::println);
    }
}
