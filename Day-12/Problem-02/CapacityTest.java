class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.myPow(-1, Integer.MIN_VALUE) != 1) throw new AssertionError("Even minimum");
        if (s.myPow(-1, Integer.MAX_VALUE) != -1) throw new AssertionError("Odd maximum");
        double actual = s.myPow(1.0 + Math.scalb(1.0, -31), Integer.MIN_VALUE);
        if (!(Math.abs(actual - Math.exp(-1)) < 1e-7)) throw new AssertionError(actual);
    }
}
