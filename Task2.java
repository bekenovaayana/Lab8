import java.util.*;
public class Task2 {
    public static void main(String[] args) {
        String text = "java is fun and java is powerful";

        HashMap<String, Integer> map = new HashMap<>();

        String[] words = text.split(" ");

        for (String word : words) {

            map.put(word, map.getOrDefault(word, 0) + 1);

        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
