# Edge tests

| Input | Expected |
|---|---|
| `"&amp;lt;"` | `"&lt;"` |
| `"&&lt;&x;"` | `"&<&x;"` |
| `"&quot;&apos;&gt;&frasl;"` | `"\"'>/"` |

Save the following as `Check.java` beside the reference. Run `javac Solution.java Check.java`, then `java Check`. A failed case throws an assertion.

```java
class Check {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!"&lt;".equals(s.entityParser("&amp;lt;"))) throw new AssertionError("Case 1");
        if (!"&<&x;".equals(s.entityParser("&&lt;&x;"))) throw new AssertionError("Case 2");
        if (!"\"'>/".equals(s.entityParser("&quot;&apos;&gt;&frasl;"))) throw new AssertionError("Case 3");
    }
}
```
