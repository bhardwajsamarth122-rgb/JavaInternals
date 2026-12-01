package learningLambdaExpression;


import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class CoreFunctionalInterfaces {
    public static void main(String[] args) {

        // 1. Function Interface ->
        Function<Integer, Integer> square = x -> x * x;
        //System.out.println(square.apply(3));

        // 2. Consumer Interface ->
        Consumer<Integer> consumer =
                x -> System.out.println("Value is : " + x);
        //consumer.accept(4);

        // 3. Supplier Interface ->
        //Supplier<IllegalArgumentException> supply = () ->  new IllegalArgumentException();
        // throw supply.get();
        Supplier<Integer> s = () -> (int)(100 * Math.random());
        //System.out.println(s.get());

        // 4. Predicate Interface ->
        Predicate<Integer> isEven = x -> x % 2 == 0;
        //System.out.println(isEven.test(3));

        List<Integer> list = new ArrayList<>(List.of(
            1,2,3,4,5,6,7,8,9,10
        ));

        // forEach use Consumer interface inside !
        //list.forEach(x -> System.out.println(x));

        // Method Reference (for inbuilt only)
        list.forEach(System.out::println);
    }
}
