# Edge tests

From this directory run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests`. A successful run exits silently. Each assertion below must hold.

1. `java.util.Arrays.equals(s.xorQueries(new int[]{2,7,3},new int[][]{{1,2},{0,0}}),new int[]{4,2})`
2. `java.util.Arrays.equals(s.xorQueries(new int[]{5,5},new int[][]{{0,1},{1,1},{0,1}}),new int[]{0,5,0})`
3. `s.xorQueries(new int[]{1000000000},new int[][]{{0,0}})[0] == 1000000000`
