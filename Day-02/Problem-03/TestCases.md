# Edge tests

| Input | Expected |
|---|---|
| `"aabb", "abcc"` | `2` |
| `"abc", "cab"` | `0` |
| `"z", "a"` | `1` |

Save the following as `Check.java` beside the reference. Run `javac Solution.java Check.java`, then `java Check`. A failed case throws an assertion.

```java
class Check {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.minSteps("aabb", "abcc") != 2) throw new AssertionError("Case 1");
        if (s.minSteps("abc", "cab") != 0) throw new AssertionError("Case 2");
        if (s.minSteps("z", "a") != 1) throw new AssertionError("Case 3");
    }
}
```
