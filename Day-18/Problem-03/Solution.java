import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> dependents = new ArrayList<>();
        int[] remaining = new int[numCourses];
        for (int i = 0; i < numCourses; i++) dependents.add(new ArrayList<>());
        for (int[] pair : prerequisites) {
            dependents.get(pair[1]).add(pair[0]);
            remaining[pair[0]]++;
        }
        ArrayDeque<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++)
            if (remaining[i] == 0) ready.add(i);
        int finished = 0;
        while (!ready.isEmpty()) {
            int course = ready.remove();
            finished++;
            for (int next : dependents.get(course))
                if (--remaining[next] == 0) ready.add(next);
        }
        return finished == numCourses;
    }
}
