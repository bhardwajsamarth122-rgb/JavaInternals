package JavaGenrics;

public class SpecificGenericClass {
    public static void main(String[] args) {
        Addition<Integer> a = new Addition<>(1,45);
        System.out.println(a.add());

        Addition<Long> a1 = new Addition<>();
        System.out.println(a1.add());
    }
}

class Addition <U extends Number> {
    U a;
    U b;

    public Addition() {}

    public Addition (U a, U b) {
        this.a = a;
        this.b = b;
    }

    public Double add () {
        if(a == null || b == null) {
            return null;
        }
        return a.doubleValue() + b.doubleValue();
    }
}
