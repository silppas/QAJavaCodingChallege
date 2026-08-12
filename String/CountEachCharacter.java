
import java.util.HashMap;
import java.util.Map;



public class CountEachCharacter {


    public static void countCharacters(String word) {

        Map<Character, Integer> map = new HashMap<>();

        for (char ch : word.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        countCharacters("malayalam");
    }
}
    
