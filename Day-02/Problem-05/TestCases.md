# Edge tests

| Input | Expected |
|---|---|
| `"aabcca"` | `3` |
| `"c"` | `1` |
| `"bbbb"` | `0` |
| `"abccba"` | `0` |

Save the following as `Check.java` beside the reference. Run `javac Solution.java Check.java`, then `java Check`. A failed case throws an assertion.

```java
class Check {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.minimumLength("aabcca") != 3) throw new AssertionError("Case 1");
        if (s.minimumLength("c") != 1) throw new AssertionError("Case 2");
        if (s.minimumLength("bbbb") != 0) throw new AssertionError("Case 3");
        if (s.minimumLength("abccba") != 0) throw new AssertionError("Case 4");
    }
}
```
