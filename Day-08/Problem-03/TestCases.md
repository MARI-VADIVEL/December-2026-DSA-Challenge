# Edge cases

Compile with `javac --release 17 Solution.java EdgeTests.java`, then run `java EdgeTests`. Each check throws on failure. The fixture supplies LeetCode’s ListNode type.

| Case | Expected condition |
|---|---|
| Singleton | `s.deleteMiddle(list(1)) == null` |
| Even middle | `same(s.deleteMiddle(list(4,7,8,9)),4,7,9)` |
| Odd middle | `same(s.deleteMiddle(list(1,2,3)),1,3)` |
