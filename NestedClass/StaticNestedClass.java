package NestedClass;

public class StaticNestedClass {

    public static void main(String[] args) {
        Outer out  = new Outer();
        Outer.Inner inner = new Outer.Inner();
        inner.fun();
        inner.fun(out.y);

        BankAccount b = new BankAccount();
        System.out.println("Annual Interest is : " + b.computeInterest(23344));
    }

}

class Outer {

    static void greetStatic() {
        System.out.println("Static Outer Greeting");
    }

    void greetWithoutStatic() {
        System.out.println("Outer Greeting");
    }

    private final static int x = 3;
    int y = 0;

    static class Inner {
        // it can have the static variables also !
        static int number = 2;

        // can only access static variables and static methods
        public void fun() {
            greetStatic();
            System.out.println("Inner Hello ! " + x + " times");
        }

        public void fun(int valOuter) {
            System.out.println(valOuter + " I Got You !");
        }
    }
}

class BankAccount {

    static class InterestCalculator {
        static double calculateYearly (double principal, double rate) {
            return principal * rate;
        }
    }

    public double computeInterest(double principal) {
        return InterestCalculator.calculateYearly(principal, 0.09);
    }

}
