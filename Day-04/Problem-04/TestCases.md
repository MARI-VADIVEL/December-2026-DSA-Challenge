# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression below must be true.

1. `s.maximumSubarraySum(new int[]{4,4,2,3},3)==9`
2. `s.maximumSubarraySum(new int[]{5,5,5},2)==0`
3. `s.maximumSubarraySum(new int[]{2,9},1)==9`
4. `s.maximumSubarraySum(java.util.stream.IntStream.rangeClosed(1,100000).toArray(),100000)==5000050000L`
