# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression below must be true.

1. `s.maxSatisfied(new int[]{4,2,5,1},new int[]{1,0,1,1},2)==8`
2. `s.maxSatisfied(new int[]{4,2},new int[]{0,0},1)==6`
3. `s.maxSatisfied(new int[]{2,3},new int[]{1,1},2)==5`
4. `s.maxSatisfied(new int[]{0},new int[]{1},1)==0`
