import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int longestValidParentheses(String s) {
        Deque<Integer> indices = new ArrayDeque<>();
        indices.push(-1);
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                indices.push(i);
            } else {
                indices.pop();
                if (indices.isEmpty()) {
                    indices.push(i);
                } else {
                    best = Math.max(best, i - indices.peek());
                }
            }
        }
        return best;
    }
}
