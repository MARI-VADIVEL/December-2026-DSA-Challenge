# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression must be true.

1. `s.searchMatrix(new int[][]{{1,4,8},{12,16,20}},12)`
2. `!s.searchMatrix(new int[][]{{1,4,8},{12,16,20}},10)`
3. `s.searchMatrix(new int[][]{{-5},{2},{9}},9)`
4. `!s.searchMatrix(new int[][]{{3}},2)`
