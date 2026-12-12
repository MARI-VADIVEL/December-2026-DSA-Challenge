class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        for (int bits = 0; bits < 729; bits++) {
            int[] a = new int[6];
            int digits = bits;
            for (int i = 0; i < a.length; i++) {
                a[i] = digits % 3 - 1;
                digits /= 3;
            }
            for (int k = 1; k <= a.length; k++) {
                int[] actual = new Solution().maxSlidingWindow(a,k);
                check(actual.length == a.length-k+1);
                for (int i = 0; i < actual.length; i++) {
                    int expected = a[i];
                    for (int j = i+1; j < i+k; j++) expected = Math.max(expected,a[j]);
                    check(actual[i] == expected);
                }
            }
        }
    }
}
