package ComparatorInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorInterfaceUsage {
    public static void main(String[] args) {

        List<Student> list = new ArrayList<>( List.of(
                new Student("Aditya", 101L, 85),
                new Student("Aditya", 105L, 83),
                new Student("Rohit", 102L, 89),
                new Student("Samarth", 104L, 90),
                new Student("Sattyam", 103L, 98)
        ));

        Comparator<Student> c1 = new SortByMarks();
        Comparator<Student> c2 = new SortByName();
        Comparator<Student> c3 = new SortByRollNo();

        Collections.sort(list, (a, b) -> {
            int res = a.getName().compareTo(b.getName());
            if(res == 0) {
                return a.getMarks() - b.getMarks();
            }
            return res;
        });

        for(Student student : list) {
            System.out.println(student.getName() + " --> " + student.getMarks() + ", rollNo : " + student.getRollNo());
        }

    }
}

class SortByName implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return o1.getName().compareTo(o2.getName());
    }
}

class SortByRollNo implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return  (int) (o1.getRollNo() - o2.getRollNo());
    }
}

class SortByMarks implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return o1.getMarks() - o2.getMarks();
    }
}

class Student {
    private String name;
    private Long rollNo;
    private int marks;

    public Student(String name, Long rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getRollNo() {
        return rollNo;
    }

    public void setRollNo(Long rollNo) {
        this.rollNo = rollNo;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

}
