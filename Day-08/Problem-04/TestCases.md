# Edge cases

Compile with `javac --release 17 Solution.java EdgeTests.java`, then run `java EdgeTests`. Each check throws on failure. The fixture supplies LeetCode’s ListNode type.

| Case | Expected condition |
|---|---|
| Empty | `s.partition(null,1) == null` |
| Stable groups | `same(s.partition(list(3,1,2,4,1),3),1,2,1,3,4)` |
| All high | `same(s.partition(list(5,3),3),5,3)` |
