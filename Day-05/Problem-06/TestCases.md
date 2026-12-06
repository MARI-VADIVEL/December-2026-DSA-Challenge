# Edge tests

From this directory run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests`. A successful run exits silently. Each assertion below must hold.

1. `s.subarraysDivByK(new int[]{-1,2,1},3) == 1`
2. `s.subarraysDivByK(new int[]{0,0},4) == 3`
3. `s.subarraysDivByK(new int[]{-3},3) == 1`
4. `s.subarraysDivByK(new int[]{1},2) == 0`
