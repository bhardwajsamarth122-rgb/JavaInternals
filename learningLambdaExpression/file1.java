package learningLambdaExpression;


public class file1 {
    public static void main(String[] args) {

        // Lambda Expression
        Calculator c = (a, b) -> a * b;

        print(2, 4, c);



    }

    public static void print(int a, int b, Calculator c) {
        System.out.println(c.calculate(a, b));
    }
}

@FunctionalInterface
interface Calculator {
    public int calculate(int a, int b);
}

class Addition implements Calculator {

    @Override
    public int calculate(int a, int b) {
        return a + b;
    }
}
