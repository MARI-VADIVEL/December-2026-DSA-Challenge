class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        for (int bits = 0; bits < 729; bits++) {
            int[] a = new int[6];
            int digits = bits;
            for (int i = 0; i < a.length; i++) {
                a[i] = 1 + digits % 3;
                digits /= 3;
            }
            for (int limit = 0; limit <= 2; limit++) {
                int best = 1;
                for (int i = 0; i < a.length; i++) {
                    int low = a[i], high = a[i];
                    for (int j = i; j < a.length; j++) {
                        low = Math.min(low, a[j]);
                        high = Math.max(high, a[j]);
                        if (high - low <= limit) best = Math.max(best, j - i + 1);
                    }
                }
                check(new Solution().longestSubarray(a, limit) == best);
            }
        }
    }
}
