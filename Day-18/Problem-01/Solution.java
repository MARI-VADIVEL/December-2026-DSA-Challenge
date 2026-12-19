import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public String destCity(List<List<String>> paths) {
        Set<String> departures = new HashSet<>();
        for (List<String> leg : paths) departures.add(leg.get(0));
        for (List<String> leg : paths) {
            String arrival = leg.get(1);
            if (!departures.contains(arrival)) return arrival;
        }
        throw new IllegalArgumentException("Expected a single trip");
    }
}
