package PillarOFOOP.Inhertence.Hierarchy;

public class HierarchalInterface {
    public static void main(String[] args) {
        Student s1 = new Student("Samarth", 12, 10, "B");
        Teacher t1 = new Teacher("sunil", 43, "Physics");

        s1.getStudent();
        System.out.println();
        t1.getTeacher();
    }
}

class Person {
    String name;
    int age;
}

class Student extends Person {
    int Class;
    String section;

    public Student(String name, int age, int aClass, String section) {
        Class = aClass;
        this.section = section;
        this.name = name;
        this.age = age;
    }

    public void getStudent() {
        System.out.println("Info of Student");
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Class : " + Class);
        System.out.println("Section : " + section);
    }

}

class Teacher extends Person {
    String subject;
    String ClassTeacherOf;

    public Teacher(String name, int age, String subject) {
        this.name = name;
        this.age = age;
        this.subject = subject;
    }

    public void getTeacher() {
        System.out.println("Info of Teacher");
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Subject Taught by him : " + subject);
        System.out.println("Class Teacher Of : " + ((ClassTeacherOf == null) ? "NA" : ClassTeacherOf));
    }
}
