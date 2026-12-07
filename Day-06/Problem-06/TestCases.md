# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression must be true.

1. `s.shipWithinDays(new int[]{3,2,2,4},2) == 6`
2. `s.shipWithinDays(new int[]{2,4,3},1) == 9`
3. `s.shipWithinDays(new int[]{2,4,3},3) == 4`
4. `s.shipWithinDays(new int[]{5},1) == 5`
