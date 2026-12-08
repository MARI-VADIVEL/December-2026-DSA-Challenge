# Edge tests

Compile with `javac --release 17 Solution.java EdgeTests.java` and run `java EdgeTests`. Each expression below must be true.

1. `Arrays.deepEquals(s.intervalIntersection(new int[][]{{1,4},{7,9}},new int[][]{{4,8}}),new int[][]{{4,4},{7,8}})`
2. `s.intervalIntersection(new int[0][],new int[][]{{1,2}}).length==0`
3. `Arrays.deepEquals(s.intervalIntersection(new int[][]{{1,3}},new int[][]{{2,3}}),new int[][]{{2,3}})`
