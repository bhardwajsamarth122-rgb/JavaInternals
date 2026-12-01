package staticKeyword;

public class StaticBasics {

    public static void main(String[] args) {
        Student student = new Student
                (
                        12, "Samarth",
                        "samarth@gmail.com", 111);
        student.printIt(student);
    }

}

class Student{
    int age;
    String name;
    String email;
    long id;
    static String college;
    static String Grade = "9.73";

    public Student(int age, String name, String email, long id) {
        this.age = age;
        this.name = name;
        this.email = email;
        this.id = id;
    }

    public Student(int age, String name, String email, long id, String college) {
        this.age = age;
        this.name = name;
        this.email = email;
        this.id = id;
        this.college = college;
    }

    public void printIt( Student student) {
        System.out.println("Student Name : " + student.name);
        System.out.println("Student age : " + student.age);
        System.out.println("Student email : " + student.email);
        System.out.println("Student id : " + student.id);
        System.out.println("Student college : " + college);
        System.out.println("Student Grade : " + Grade);
    }

    static {
        college = "IIT G";
    }

}
