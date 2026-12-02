# Edge tests

| Input | Expected |
|---|---|
| `"1210"` | `true` |
| `"9"` | `false` |
| `"030"` | `false` |

Save the following as `Check.java` beside the reference. Run `javac Solution.java Check.java`, then `java Check`. A failed case throws an assertion.

```java
class Check {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.digitCount("1210") != true) throw new AssertionError("Case 1");
        if (s.digitCount("9") != false) throw new AssertionError("Case 2");
        if (s.digitCount("030") != false) throw new AssertionError("Case 3");
    }
}
```
