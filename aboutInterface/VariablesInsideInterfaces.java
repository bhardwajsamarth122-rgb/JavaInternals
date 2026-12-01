package aboutInterface;

public class VariablesInsideInterfaces {
    public static void main(String[] args) {
        MathConstant m = new Random();
        m.fun();
        System.out.println(MathConstant.PI_VALUE);
    }
}

interface MathConstant {
    // java automatically add "public static final"
    double PI_VALUE = 3.14;
    int VALUE = 10;

    void fun();
}

class Random implements MathConstant {
    @Override
    public void fun () {
        System.out.println(PI_VALUE);
    }
}
