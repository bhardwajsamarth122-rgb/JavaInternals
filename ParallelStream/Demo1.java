package ParallelStream;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,10));

        System.out.println("<------------- Sequential Stream ------------------->");
        // Sequential Stream
        list.stream()
                .map(x -> x * 2)
                .forEach(x -> System.out.print(x + " "));

        System.out.println();
        System.out.println("<------------- Parallel Stream ------------------->");
        // Parallel Stream
        list.parallelStream()
                .map(x -> x * 2)
                .forEach(x -> System.out.print(x + " "));
                //.forEachOrdered(x -> System.out.print(x + " "));  // yeh again, ordered kar dega !
    }
}
