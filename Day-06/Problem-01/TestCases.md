# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression must be true.

1. `s.maximumCount(new int[]{-4,-2,0,0,3}) == 2`
2. `s.maximumCount(new int[]{0,0}) == 0`
3. `s.maximumCount(new int[]{1,2}) == 2`
4. `s.maximumCount(new int[]{-1}) == 1`
