# Edge cases

Compile with `javac --release 17 Solution.java EdgeTests.java`, then run `java EdgeTests`. Each check throws on failure. The fixture supplies LeetCode’s ListNode type.

| Case | Expected condition |
|---|---|
| Equal bounds | `same(s.reverseBetween(list(4),1,1),4)` |
| Whole list | `same(s.reverseBetween(list(1,2,3),1,3),3,2,1)` |
| Interior | `same(s.reverseBetween(list(2,4,6,8,9),2,4),2,8,6,4,9)` |
