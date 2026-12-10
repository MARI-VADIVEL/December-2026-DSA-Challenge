class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.validateStackSequences(new int[]{1,2,3}, new int[]{2,3,1}))) {
            throw new AssertionError("Interleaved");
        }
        if (!(!s.validateStackSequences(new int[]{1,2,3}, new int[]{3,1,2}))) {
            throw new AssertionError("Buried value");
        }
        if (!(s.validateStackSequences(new int[]{0}, new int[]{0}))) {
            throw new AssertionError("Singleton");
        }
    }
}
