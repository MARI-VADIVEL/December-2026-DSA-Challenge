# Edge tests

Compile with `javac --release 17 Solution.java EdgeTests.java` and run `java EdgeTests`. Each expression below must be true.

1. `s.eraseOverlapIntervals(new int[][]{{1,5},{1,2},{2,4},{4,6}})==1`
2. `s.eraseOverlapIntervals(new int[][]{{-4,-2},{-2,0}})==0`
3. `s.eraseOverlapIntervals(new int[][]{{1,2},{1,2},{1,2}})==2`
