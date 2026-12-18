import java.util.ArrayDeque;

class Solution {
    public int findCircleNum(int[][] connected) {
        boolean[] seen = new boolean[connected.length];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int groups = 0;
        for (int seed = 0; seed < connected.length; seed++) {
            if (seen[seed]) continue;
            groups++;
            seen[seed] = true;
            stack.push(seed);
            while (!stack.isEmpty()) {
                int city = stack.pop();
                for (int other = 0; other < connected.length; other++) {
                    if (connected[city][other] == 0 || seen[other]) continue;
                    seen[other] = true;
                    stack.push(other);
                }
            }
        }
        return groups;
    }
}
