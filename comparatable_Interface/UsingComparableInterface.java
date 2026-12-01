package comparatable_Interface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class UsingComparableInterface {

    public static class Student{
        String name;
        int marks;
        public Student (String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public static void fill(List<Student> list) {
        Student s1 = new Student("Samarth", 83);
        Student s2 = new Student("Samarth", 92);
        Student s3 = new Student("Aditya", 23);
        list.add(s1);
        list.add(s2);
        list.add(s3);
    }

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        fill(students);

        students.sort(
                (a, b) -> {
            int result = a.name.compareTo(b.name);
            if(result == 0) {
                return Integer.compare(b.marks, a.marks);
            }
            return result;
        }
        );

        Iterator iterator = students.iterator();

        while(iterator.hasNext()) {
            Student student = (Student) iterator.next();
            System.out.println("Name : " + student.name
                    + "\n" +
                    "Marks : " + student.marks
                    + "\n");
        }
    }

}
