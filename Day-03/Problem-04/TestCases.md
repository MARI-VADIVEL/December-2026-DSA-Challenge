# Edge cases

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` from this directory. A successful run exits silently.

1. `s.areSentencesSimilar("we code today","we can code today")`
2. `s.areSentencesSimilar("a a","a a")`
3. `!s.areSentencesSimilar("a b c","a x b y c")`
4. `!s.areSentencesSimilar("A","a")`
