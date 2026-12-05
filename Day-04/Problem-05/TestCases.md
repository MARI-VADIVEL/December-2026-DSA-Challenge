# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression below must be true.

1. `s.maxSubarrayLength(new int[]{1,2,1,1,3},2)==4`
2. `s.maxSubarrayLength(new int[]{2,1,1},1)==2`
3. `s.maxSubarrayLength(new int[]{7,7,7},2)==2`
4. `s.maxSubarrayLength(new int[]{1},1)==1`
