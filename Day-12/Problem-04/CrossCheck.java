class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n = 1; n <= 200; n++) {
            java.util.List<Integer> row = new java.util.ArrayList<>();
            for (int i = 1; i <= n; i++) row.add(i);
            boolean left = true;
            while (row.size() > 1) {
                if (!left) java.util.Collections.reverse(row);
                java.util.List<Integer> kept = new java.util.ArrayList<>();
                for (int i = 1; i < row.size(); i += 2) kept.add(row.get(i));
                if (!left) java.util.Collections.reverse(kept);
                row = kept;
                left = !left;
            }
            if (s.lastRemaining(n) != row.get(0)) throw new AssertionError(n);
        }
    }
}
