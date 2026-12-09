import java.util.HashMap;
import java.util.Map;

class Solution5 {
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> map1 = new HashMap<>();
        Map<String, Integer> map2 = new HashMap<>();

        // 1. Count frequency of each word in words1
        for (String w : words1) {
            map1.put(w, map1.getOrDefault(w, 0) + 1); // Blank 1
        }

        // 2. Count frequency of each word in words2
        for (String w : words2) {
            map2.put(w, map2.getOrDefault(w, 0) + 1); // Blank 2
        }

        int count = 0;

        // 3. Check which words appear once in BOTH maps
        for (String w : words1) {
            if (map1.get(w) == 1 && map2.getOrDefault(w, 0) == 1) { // Blanks 3 & 4
                count++;
            }
        }

        return count;
    }
}