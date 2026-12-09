# Edge cases

Compile with `javac --release 17 Solution.java EdgeTests.java`, then run `java EdgeTests`. Each check throws on failure. The fixture supplies LeetCode’s ListNode type.

| Case | Expected condition |
|---|---|
| Equal values, distinct nodes | `s.getIntersectionNode(list(2), list(2)) == null` |
| Shared head | `s.getIntersectionNode(shared, shared) == shared` |
| Unequal prefixes | `s.getIntersectionNode(prefix(4,shared), prefix(2,prefix(3,shared))) == shared` |
