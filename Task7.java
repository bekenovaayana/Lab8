import java.util.HashMap;

public class Task7 {

    public static void main(String[] args) {

        HashMap<String, Student> map = new HashMap<>();

        map.put("S101", new Student("Anna", 3.5));
        map.put("S102", new Student("John", 3.9));
        map.put("S103", new Student("Mike", 2.8));

        Student topStudent = null;

        for (Student s : map.values()) {

            if (topStudent == null || s.gpa > topStudent.gpa) {
                topStudent = s;
            }
        }

        System.out.println("Top Student: " + topStudent.name + " GPA: " + topStudent.gpa);
    }
}