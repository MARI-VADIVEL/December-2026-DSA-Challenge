# Edge cases

Each assertion should be true. Run [EdgeTests.java](EdgeTests.java) to verify.

- `s.networkDelayTime(new int[][]{{1,2,8},{1,3,2},{3,2,3}},3,1)==5`
- `s.networkDelayTime(new int[][]{{1,2,0}},2,1)==0`
- `s.networkDelayTime(new int[][]{{1,2,1}},2,2)==-1`
