# Edge tests

From this directory run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests`. A successful run exits silently. Each assertion below must hold.

1. `s.findMaxLength(new int[]{0,0,1,0,1}) == 4`
2. `s.findMaxLength(new int[]{1,0}) == 2`
3. `s.findMaxLength(new int[]{0,0,0}) == 0`
4. `s.findMaxLength(new int[]{1,0,1,0,1,0}) == 6`
