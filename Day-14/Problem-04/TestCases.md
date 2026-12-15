# Edge cases

Read tree arguments in level order. Each assertion lists the input and expected result.

- `s.rightSideView(null).isEmpty()`
- `s.rightSideView(tree(1,2,3,null,5)).equals(List.of(1,3,5))`
- `s.rightSideView(tree(1,null,2,3)).equals(List.of(1,2,3))`
