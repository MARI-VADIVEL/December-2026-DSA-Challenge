import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> dependents = new ArrayList<>();
        for (int i = 0; i < n; i++) dependents.add(new ArrayList<>());
        int[] remaining = new int[n];
        for (int[] edge : relations) {
            int before = edge[0] - 1;
            int after = edge[1] - 1;
            dependents.get(before).add(after);
            remaining[after]++;
        }
        int[] finish = time.clone();
        ArrayDeque<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < n; i++)
            if (remaining[i] == 0) ready.add(i);
        int months = 0;
        while (!ready.isEmpty()) {
            int course = ready.remove();
            months = Math.max(months, finish[course]);
            for (int next : dependents.get(course)) {
                finish[next] = Math.max(finish[next], finish[course] + time[next]);
                if (--remaining[next] == 0) ready.add(next);
            }
        }
        return months;
    }
}
