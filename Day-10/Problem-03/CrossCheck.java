class CrossCheck {
    static int[] expected(int[] input, int k) {
        int[] best = null;
        for (int mask = 0; mask < (1 << input.length); mask++) {
            if (Integer.bitCount(mask) != k) continue;
            int[] candidate = new int[k];
            int size = 0;
            for (int i = 0; i < input.length; i++) {
                if ((mask & (1 << i)) != 0) candidate[size++] = input[i];
            }
            if (best == null || java.util.Arrays.compare(candidate, best) < 0) best = candidate;
        }
        return best;
    }

    static void enumerate(int[] input, int index) {
        if (index == input.length) {
            for (int k = 1; k <= input.length; k++) {
                if (!java.util.Arrays.equals(new Solution().mostCompetitive(input, k), expected(input, k))) throw new AssertionError(java.util.Arrays.toString(input));
            }
            return;
        }
        for (int value = 1; value <= 3; value++) {
            input[index] = value;
            enumerate(input, index + 1);
        }
    }

    public static void main(String[] args) {
        for (int length = 1; length <= 7; length++) {
            enumerate(new int[length], 0);
        }
    }
}
