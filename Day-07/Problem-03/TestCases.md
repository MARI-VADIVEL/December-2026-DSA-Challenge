# Edge tests

Compile with `javac --release 17 Solution.java EdgeTests.java` and run `java EdgeTests`. Each expression below must be true.

1. `Arrays.deepEquals(s.merge(new int[][]{{4,7},{1,4},{9,9}}),new int[][]{{1,7},{9,9}})`
2. `Arrays.deepEquals(s.merge(new int[][]{{1,10},{2,3},{7,12}}),new int[][]{{1,12}})`
3. `Arrays.deepEquals(s.merge(new int[][]{{1,1},{2,2}}),new int[][]{{1,1},{2,2}})`
