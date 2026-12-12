class CapacityTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        int[] input = new int[100000];
        int k = 10000;
        for (int i = 0; i < input.length; i++) input[i] = 10000 - i % k;
        int[] result = new Solution().maxSlidingWindow(input,k);
        check(result.length == input.length - k + 1);
        for (int maximum : result) check(maximum == 10000);
    }
}
