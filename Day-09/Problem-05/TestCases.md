# Edge cases

| Case | Expected condition |
|---|---|
| Empty | <code>s.longestValidParentheses("") == 0</code> |
| Boundary reset | <code>s.longestValidParentheses(")()())") == 4</code> |
| Nested | <code>s.longestValidParentheses("(()())") == 6</code> |
| Extra opening | <code>s.longestValidParentheses("(()") == 2</code> |
