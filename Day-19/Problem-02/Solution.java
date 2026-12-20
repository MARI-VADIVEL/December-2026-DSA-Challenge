class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        Groups groups = new Groups(edges.length + 1);
        for (int[] edge : edges) {
            if (!groups.join(edge[0], edge[1])) return edge;
        }
        throw new IllegalArgumentException("Expected a tree with one extra edge");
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
