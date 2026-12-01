package AboutEnum;

public class BeforeEnum {
    public static void main(String[] args) {

        int status = PaymentStatus1.FAILED;
        System.out.println(status);

        // This is an example
        int status2 = Role.STUDENT;

    }
}

/*
    Problem -:
    1 Type Safety
    2 Poor Readability
    3 No Grouping of related entity!
*/

class PaymentStatus1 {
    public static final int SUCCESS = 1;
    public static final int FAILED = 2;
    public static final int PENDING = 3;
}

class Role {
    public static final int ADMIN = 1;
    public static final int STUDENT = 0;
}