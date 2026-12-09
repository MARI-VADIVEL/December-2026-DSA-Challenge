# Edge cases

Compile with `javac --release 17 Solution.java EdgeTests.java`, then run `java EdgeTests`. Each check throws on failure. The fixture supplies LeetCode’s ListNode type.

| Case | Expected condition |
|---|---|
| Middle stays fixed | `same(s.swapNodes(list(1,2,3),2),1,2,3)` |
| Opposite ends | `same(s.swapNodes(list(1,2,3),3),3,2,1)` |
| Interior | `same(s.swapNodes(list(1,3,5,7,9),2),1,7,5,3,9)` |
