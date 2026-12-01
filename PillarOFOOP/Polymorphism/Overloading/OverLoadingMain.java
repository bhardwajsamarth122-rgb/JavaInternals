package PillarOFOOP.Polymorphism.Overloading;

public class OverLoadingMain {

    // static class Only uses static methods
    static public void add(int a, int b) {
        System.out.println("Integer addition : " + a+b);
    }

    static public void add(Long a, Long b) {
        System.out.println("Long addition : " + a+b);
    }
    public static void main(String[] args) {
        int a = 1 , b = 2;
        Long a_ = 23L, b_ = 203L;
        add(a, b);
        add(a_, b_);
    }
}
