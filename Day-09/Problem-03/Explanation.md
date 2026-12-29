# Evaluate Reverse Polish Notation

## Direct approach

Repeatedly scan for two adjacent numbers followed by an operator and replace the triple. Array shifting can take O(n²) time and O(n) space.

## Stack algorithm and interview explanation

The stack stores values of completed expressions still available as operands. A literal adds a completed expression. An operator replaces its left and right subexpressions with their combined result. One value remains after a valid expression.

## Dry run

8 → [8]. Read 3 → [8,3]. Subtract → [5]. Read 2 → [5,2]. Multiply → [10].

## Complexity

O(n) time and O(n) auxiliary space for n bounded-length tokens.

## Common mistake

The first pop supplies the right operand. Parse negative literals such as "-3" as numbers.

## Check operand direction

The tokens `7 -3 / 4 -` produce -2 and then -6. Flooring the quotient would give -7 at the end. Reversing the subtraction would give 6.

For nonzero b, Java truncates toward zero. The remainder a − q·b has magnitude below |b| and, unless zero, the sign of a. These properties uniquely determine q.

See [PropertyTest.java](PropertyTest.java) for the executable check.
