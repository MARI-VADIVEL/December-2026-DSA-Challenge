# Edge tests

Compile with `javac --release 17 Solution.java EdgeTests.java` and run `java EdgeTests`. Each expression below must be true.

1. `s.haveConflict(new String[]{"09:15","10:00"},new String[]{"10:00","10:20"})`
2. `!s.haveConflict(new String[]{"18:00","19:00"},new String[]{"17:15","17:59"})`
3. `s.haveConflict(new String[]{"00:00","23:59"},new String[]{"11:11","11:11"})`
