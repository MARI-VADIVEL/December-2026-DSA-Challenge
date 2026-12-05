# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression below must be true.

1. `s.countSubarrays(new int[]{2,1,3},8)==4`
2. `s.countSubarrays(new int[]{1},1)==0`
3. `s.countSubarrays(new int[]{3,3},12)==2`
4. `s.countSubarrays(java.util.stream.IntStream.range(0,100000).map(i -> 1).toArray(),1000000000000000L)==5000050000L`
