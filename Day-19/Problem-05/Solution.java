class Solution {
    public int maxNumEdgesToRemove(int n, int[][] edges) {
        Groups alice = new Groups(n + 1);
        Groups bob = new Groups(n + 1);
        int aliceLinks = 0;
        int bobLinks = 0;
        int kept = 0;
        for (int[] edge : edges) {
            if (edge[0] == 3 && alice.join(edge[1], edge[2])) {
                bob.join(edge[1], edge[2]);
                aliceLinks++;
                bobLinks++;
                kept++;
            }
        }
        for (int[] edge : edges) {
            if (edge[0] == 1 && alice.join(edge[1], edge[2])) {
                aliceLinks++;
                kept++;
            }
            if (edge[0] == 2 && bob.join(edge[1], edge[2])) {
                bobLinks++;
                kept++;
            }
        }
        if (aliceLinks != n - 1 || bobLinks != n - 1) return -1;
        return edges.length - kept;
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
