# Edge cases

| Case | Expected condition |
|---|---|
| Interleaved | <code>s.validateStackSequences(new int[]{1,2,3}, new int[]{2,3,1})</code> |
| Buried value | <code>!s.validateStackSequences(new int[]{1,2,3}, new int[]{3,1,2})</code> |
| Singleton | <code>s.validateStackSequences(new int[]{0}, new int[]{0})</code> |
