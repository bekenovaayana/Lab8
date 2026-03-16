import java.util.*;

class NameComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

public class Task4 {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Anna", 3.5));
        students.add(new Student("John", 3.9));
        students.add(new Student("Mike", 2.8));

        Collections.sort(students, new NameComparator());

        for (Student s : students) {
            System.out.println(s);
        }
    }
} 