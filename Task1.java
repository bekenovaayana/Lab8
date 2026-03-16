import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();

        students.put("Anna", 85);
        students.put("John", 92);
        students.put("Mike", 78);
        students.put("Sara", 95);

       for(Map.Entry<String, Integer> entry : students.entrySet()){
        System.out.println(entry.getKey() + "->" + entry.getValue());
       }

       String topStudent = " ";
       int maxScore = 0;

       for(Map.Entry<String, Integer> entry : students.entrySet()){
        if(entry.getValue() > maxScore){
            maxScore = entry.getValue();
            topStudent = entry.getKey(); 
        }
       }

        System.out.println("Top student: " + topStudent + " Score: " + maxScore);

    } 
}
