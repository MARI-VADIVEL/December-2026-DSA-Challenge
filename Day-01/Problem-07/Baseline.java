// AI-assisted comparison implementation.
// Enumerate the ordered pairs and validate both new words. Identical ideas fail the membership check. O(n²L) expected time for maximum word length L, O(n + L) auxiliary space. Small inputs only.
import java.util.*;

class Baseline {
    public long distinctNames(String[] ideas) {
        Set<String> original = new HashSet<>(Arrays.asList(ideas));
        long count = 0;
        for (String first : ideas) {
            for (String second : ideas) {
                String swappedFirst = second.charAt(0) + first.substring(1);
                String swappedSecond = first.charAt(0) + second.substring(1);
                if (!original.contains(swappedFirst) && !original.contains(swappedSecond)) count++;
            }
        }
        return count;
    }
}
