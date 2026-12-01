package NestedClass;

public class AnonymousClass {
    public static void main(String[] args) {
        DemoOuter d1 = new DemoOuter();
        d1.greetMe();

        // Anonymous Class
        DemoOuter d2 = new DemoOuter() {

            String name = "Sudama";

            void greetFrom() {
                System.out.println("From " + name + " : ");
            }

            @Override
            public void greetMe() {
                greetFrom();
                System.out.println("Hello Krishna !");
            }

        };

        d2.greetMe();

    }
}

class DemoOuter {
    void greetMe() {
        System.out.println("Hello Samarth Bhardwaj");
    }
}
