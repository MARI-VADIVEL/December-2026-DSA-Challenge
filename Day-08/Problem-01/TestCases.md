# Edge cases

Compile with `javac --release 17 Solution.java EdgeTests.java`, then run `java EdgeTests`. Each check throws on failure. The fixture supplies LeetCode’s ListNode type.

| Case | Expected condition |
|---|---|
| Single zero | `s.getDecimalValue(list(0)) == 0` |
| Leading zero | `s.getDecimalValue(list(0,1,0)) == 2` |
| Four bits | `s.getDecimalValue(list(1,1,0,1)) == 13` |
