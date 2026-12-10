import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> values = new ArrayDeque<>();
        for (String token : tokens) {
            if (token.length() == 1 && "+-*/".contains(token)) {
                int right = values.pop();
                int left = values.pop();
                int result = switch (token) {
                    case "+" -> left + right;
                    case "-" -> left - right;
                    case "*" -> left * right;
                    default -> left / right;
                };
                values.push(result);
            } else {
                values.push(Integer.parseInt(token));
            }
        }
        return values.pop();
    }
}
