# Edge tests

| Input | Expected |
|---|---|
| `"aabbc", 3` | `true` |
| `"abc", 2` | `false` |
| `"aa", 3` | `false` |
| `"aaaa", 1` | `true` |

Save the following as `Check.java` beside the reference. Run `javac Solution.java Check.java`, then `java Check`. A failed case throws an assertion.

```java
class Check {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.canConstruct("aabbc", 3) != true) throw new AssertionError("Case 1");
        if (s.canConstruct("abc", 2) != false) throw new AssertionError("Case 2");
        if (s.canConstruct("aa", 3) != false) throw new AssertionError("Case 3");
        if (s.canConstruct("aaaa", 1) != true) throw new AssertionError("Case 4");
    }
}
```
