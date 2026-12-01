package NestedClass;

public class InnerClass {
    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        //inner.fun();

        OuterClass.InnerClass inner1 = new OuterClass().new InnerClass();
        //inner1.fun();

        OuterClass.InnerClass.fun2();
        inner1.fun2(); // warning Because static method should be called by class name!
    }
}

class OuterClass {
    int x = 10;

    class InnerClass {
        int x = 199;
        public void fun() {
            System.out.println("I am Having Fun");
            System.out.println("Outer : " + OuterClass.this.x);
            System.out.println("Inner : " + x);
        }

        static void fun2() {
            System.out.println("Static Method is Also Running");
        }

    }

}
