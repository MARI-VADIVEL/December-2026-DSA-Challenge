# Edge cases

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` from this directory. A successful run exits silently.

1. `s.reversePrefix("abac",'b').equals("baac")`
2. `s.reversePrefix("abcb",'b').equals("bacb")`
3. `s.reversePrefix("abc",'z').equals("abc")`
4. `s.reversePrefix("abc",'a').equals("abc")`
