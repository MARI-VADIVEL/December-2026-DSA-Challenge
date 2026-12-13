class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (double base : new double[]{-1.25, -0.75, 0.5, 1.1}) {
            for (int n = -18; n <= 18; n++) {
                double expected = 1;
                for (int i = 0; i < Math.abs(n); i++) {
                    expected *= n < 0 ? 1 / base : base;
                }
                double actual = s.myPow(base, n);
                if (!(Math.abs(expected - actual) <= 1e-12 * Math.abs(expected))) {
                    throw new AssertionError(base + " ^ " + n);
                }
            }
        }
    }
}
