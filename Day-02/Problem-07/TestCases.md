# Edge tests

| Input | Expected |
|---|---|
| `"SSPPSS"` | `3` |
| `"PP"` | `0` |
| `"SSS"` | `0` |
| `"PSSP"` | `1` |
| `"SSPSSPPSS"` | `6` |

Save the following as `Check.java` beside the reference. Run `javac Solution.java Check.java`, then `java Check`. A failed case throws an assertion.

```java
class Check {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.numberOfWays("SSPPSS") != 3) throw new AssertionError("Case 1");
        if (s.numberOfWays("PP") != 0) throw new AssertionError("Case 2");
        if (s.numberOfWays("SSS") != 0) throw new AssertionError("Case 3");
        if (s.numberOfWays("PSSP") != 1) throw new AssertionError("Case 4");
        if (s.numberOfWays("SSPSSPPSS") != 6) throw new AssertionError("Case 5");
    }
}
```
