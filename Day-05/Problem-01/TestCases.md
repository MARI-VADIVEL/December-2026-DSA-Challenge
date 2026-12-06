# Edge tests

From this directory run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests`. A successful run exits silently. Each assertion below must hold.

1. `s.largestAltitude(new int[]{-4,6,-1}) == 2`
2. `s.largestAltitude(new int[]{-8,-2}) == 0`
3. `s.largestAltitude(new int[]{0}) == 0`
4. `s.largestAltitude(new int[]{3,2}) == 5`
