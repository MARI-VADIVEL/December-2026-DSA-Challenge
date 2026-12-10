# Edge cases

| Case | Expected condition |
|---|---|
| Cascade | <code>s.makeGood("abBAx").equals("x")</code> |
| Same case | <code>s.makeGood("aa").equals("aa")</code> |
| Empty result | <code>s.makeGood("Zz").isEmpty()</code> |
