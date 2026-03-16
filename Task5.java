import java.util.*;

public class Task5 {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Anna", 3.5));
        students.add(new Student("John", 3.9));
        students.add(new Student("Mike", 2.8));

        // Sort by GPA
        Collections.sort(students);

        System.out.println("Sorted by GPA:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by Name
        Collections.sort(students, new NameComparator());

        System.out.println("\nSorted by Name:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}