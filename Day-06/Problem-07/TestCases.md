# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression must be true.

1. `s.smallestDistancePair(new int[]{1,1,4,7},4) == 3`
2. `s.smallestDistancePair(new int[]{7,1,4,1},6) == 6`
3. `s.smallestDistancePair(new int[]{5,5,5},2) == 0`
4. `s.smallestDistancePair(new int[]{0,1000000},1) == 1000000`
