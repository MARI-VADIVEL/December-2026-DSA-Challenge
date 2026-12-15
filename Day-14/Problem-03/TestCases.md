# Edge cases

Read tree arguments in level order. Each assertion lists the input and expected result.

- `s.largestValues(null).isEmpty()`
- `s.largestValues(tree(Integer.MIN_VALUE)).equals(List.of(Integer.MIN_VALUE))`
- `s.largestValues(tree(-1,-7,-3)).equals(List.of(-1,-3))`
