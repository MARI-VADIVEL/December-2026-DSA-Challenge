# Edge tests

From this directory run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests`. A successful run exits silently. Each assertion below must hold.

1. `s.numSubmatrixSumTarget(new int[][]{{1,-1},{0,1}},0) == 3`
2. `s.numSubmatrixSumTarget(new int[][]{{0,0,0}},0) == 6`
3. `s.numSubmatrixSumTarget(new int[][]{{1},{-1},{1}},1) == 3`
4. `s.numSubmatrixSumTarget(new int[][]{{2}},3) == 0`
