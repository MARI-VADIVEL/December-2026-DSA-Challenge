# Edge tests

| Input | Expected |
|---|---|
| `"aabbcc"` | `true` |
| `"aab"` | `false` |
| `"z"` | `true` |

Save the following as `Check.java` beside the reference. Run `javac Solution.java Check.java`, then `java Check`. A failed case throws an assertion.

```java
class Check {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.areOccurrencesEqual("aabbcc") != true) throw new AssertionError("Case 1");
        if (s.areOccurrencesEqual("aab") != false) throw new AssertionError("Case 2");
        if (s.areOccurrencesEqual("z") != true) throw new AssertionError("Case 3");
    }
}
```
