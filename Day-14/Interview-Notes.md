# Interview revision

For [4,2,7,1,3], preorder is 4,2,1,3,7 and level order is 4,2,7,1,3. A FIFO queue finishes older levels first. A DFS stack can store descendants before siblings.

For #543 and #124, draw two arms meeting at one node. Both arms can contribute to a complete path. Only one arm can attach to a parent. Explain how an all-negative tree changes the initial value of the best path sum.

In #515 a level maximum may occur anywhere. In #199 the first node at each depth during right-first DFS supplies that level’s visible value.
