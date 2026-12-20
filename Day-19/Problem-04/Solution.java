class Solution {
    public boolean equationsPossible(String[] equations) {
        Groups letters = new Groups(26);
        for (String equation : equations) {
            if (equation.charAt(1) == '=')
                letters.join(equation.charAt(0) - 'a', equation.charAt(3) - 'a');
        }
        for (String equation : equations) {
            if (equation.charAt(1) == '!' &&
                letters.root(equation.charAt(0) - 'a') == letters.root(equation.charAt(3) - 'a'))
                return false;
        }
        return true;
    }

    private static class Groups {
        private final int[] parent;
        private final int[] size;

        Groups(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int root(int node) {
            while (node != parent[node]) {
                parent[node] = parent[parent[node]];
                node = parent[node];
            }
            return node;
        }

        boolean join(int a, int b) {
            int left = root(a);
            int right = root(b);
            if (left == right) return false;
            if (size[left] < size[right]) {
                int tmp = left;
                left = right;
                right = tmp;
            }
            parent[right] = left;
            size[left] += size[right];
            return true;
        }
    }
}
