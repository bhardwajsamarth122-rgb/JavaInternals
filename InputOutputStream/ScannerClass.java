package InputOutputStream;

import java.util.*;

public class ScannerClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Name : ");
        String name = sc.nextLine();
        System.out.print("Enter the age : ");
        int age = sc.nextInt();
        System.out.println("Name : " + name + "\n" + "Age : " + age);
    }
}
