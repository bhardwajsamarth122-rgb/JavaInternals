package AutoBoxingUnBoxing;

public class AutoAndUnboxing {
    public static void main(String[] args) {
        int x = 10;
        Integer y = x; // AutoBoxing

        Integer x1 = 10;
        int y1 = x1.intValue(); // UnBoxing

        Integer a = 10;
        Integer b = 100;
        int sum = a + b;
        System.out.println(sum);

//        Integer x_ = null;
//        int y_ = x_;

        //System.out.println(y_); // runTime error -> null Pointer exception

        Integer a_ = 10;
        Integer b_  = 10;

        System.out.println(a_ == b_);
        System.out.println(a_.intValue() == b_.intValue());
        System.out.println(a_.equals(b_));
    }
}
