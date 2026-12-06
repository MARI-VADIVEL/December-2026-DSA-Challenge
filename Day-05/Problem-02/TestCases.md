# Edge tests

From this directory run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests`. A successful run exits silently. Each assertion below must hold.

1. `java.util.Arrays.equals(s.leftRightDifference(new int[]{2,5,3}),new int[]{8,1,7})`
2. `java.util.Arrays.equals(s.leftRightDifference(new int[]{9}),new int[]{0})`
3. `java.util.Arrays.equals(s.leftRightDifference(new int[]{4,4,4}),new int[]{8,0,8})`
