package Examples;
import java.util.HashMap;

public class AnagramUsingHashMap {

    public static void main(String[] args) {

        String s1 = "god";
        String s2 = "dog";

        // Convert to lowercase
        // s1 = s1.toLowerCase();
        // s2 = s2.toLowerCase();

        // If lengths are different, not anagram
        if (s1.length() != s2.length()) {
            System.out.println(false);
            return;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // Count characters of first string
        for (char c : s1.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Decrease count using second string
        for (char c : s2.toCharArray()) {
            if (!map.containsKey(c)) {
                System.out.println(false);
                return;
            }

            map.put(c, map.get(c) - 1);

            if (map.get(c) == 0) {
                map.remove(c);
            }
        }

        // If map is empty → anagram
        System.out.println(map.isEmpty());
    }
}
