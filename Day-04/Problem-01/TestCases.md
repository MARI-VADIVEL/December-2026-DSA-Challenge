# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression below must be true.

1. `s.minimumRecolors("WWBBW",3)==1`
2. `s.minimumRecolors("WW",2)==2`
3. `s.minimumRecolors("B",1)==0`
4. `s.minimumRecolors("WWBBB",3)==0`
