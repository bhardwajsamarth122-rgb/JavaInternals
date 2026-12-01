package NestedClass;

public class LocalClass {
    public static void main(String[] args) {

        Outer1 outer = new Outer1();
        outer.greet();

    }
}

class Outer1 {
    void greet() {
        class Local {
            void sayHello () {
                System.out.println("Hello !!");
            }
        }
        Local local = new Local();
        local.sayHello();
    }


}
