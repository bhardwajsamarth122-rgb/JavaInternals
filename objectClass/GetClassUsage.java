package objectClass;

public class GetClassUsage {
    public static void main(String[] args) {
        A a = new A();
        Object o = a.getB();
        System.out.println(o.getClass());
        System.out.println(o.getClass().getName());
    }
}

class A {
    private BIsBest b = new BIsBest();
    BIsBest getB() {
        return b;
    }
}

class BIsBest {
}
