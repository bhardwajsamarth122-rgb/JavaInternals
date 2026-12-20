package ExceptionHandelling;

import java.util.Scanner;

public class Demo1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a : ");
        double a = sc.nextDouble();
        System.out.print("Enter b : ");
        double b = sc.nextDouble();

        try{
            System.out.printf("%.2f%n", a / b);
        } catch(ArithmeticException e) {
            System.out.println("b Can not be zero");
        }
    }
}
