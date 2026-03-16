import java.util.*;

class Student implements Comparable<Student> {

    String name;
    double gpa;

    Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }

    public String toString() {
        return name + " GPA: " + gpa;
    }
}

public class Task3 {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Anna", 3.5));
        students.add(new Student("John", 3.9));
        students.add(new Student("Mike", 2.8));

        Collections.sort(students);

        for (Student s : students) {
            System.out.println(s);
        }
    }
}  