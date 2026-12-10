# Edge cases

| Case | Expected condition |
|---|---|
| Operand order | <code>s.evalRPN(new String[]{"8","3","-","2","*"}) == 10</code> |
| Negative division | <code>s.evalRPN(new String[]{"-7","3","/"}) == -2</code> |
| Single literal | <code>s.evalRPN(new String[]{"-11"}) == -11</code> |
