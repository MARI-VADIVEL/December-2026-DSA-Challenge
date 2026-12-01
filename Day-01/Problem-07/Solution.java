// AI-assisted reference solution for Java 17.
import java.util.*;

class Solution {
    public long distinctNames(String[] ideas) {
        List<Set<String>> buckets = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            buckets.add(new HashSet<>());
        }
        for (String idea : ideas) {
            buckets.get(idea.charAt(0) - 'a').add(idea.substring(1));
        }
        long total = 0;
        for (int a = 0; a < 26; a++) {
            Set<String> first = buckets.get(a);
            for (int b = a + 1; b < 26; b++) {
                Set<String> second = buckets.get(b);
                int shared = 0;
                for (String suffix : first) {
                    if (second.contains(suffix)) {
                        shared++;
                    }
                }
                total += 2L * (first.size() - shared) * (second.size() - shared);
            }
        }
        return total;
    }
}
