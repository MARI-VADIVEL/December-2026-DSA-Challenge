# Edge cases

Compile with `javac --release 17 Solution.java EdgeTests.java`, then run `java EdgeTests`. Each check throws on failure. The fixture supplies LeetCode’s ListNode type.

| Case | Expected condition |
|---|---|
| No lists | `s.mergeKLists(new ListNode[0]) == null` |
| All empty | `s.mergeKLists(new ListNode[]{null,null}) == null` |
| Duplicates across lists | `same(s.mergeKLists(new ListNode[]{list(1,5),list(2,3),null,list(2,8)}),1,2,2,3,5,8)` |
| Negative values | `same(s.mergeKLists(new ListNode[]{list(-3,2),list(-1)}),-3,-1,2)` |
