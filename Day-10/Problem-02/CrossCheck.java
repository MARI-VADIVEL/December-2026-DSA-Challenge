class CrossCheck {
    static int expected(int[] input) {
        int best = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = i + 1; j < input.length; j++) {
                if (input[i] <= input[j]) best = Math.max(best, j - i);
            }
        }
        return best;
    }

    static void enumerate(int[] input, int index) {
        if (index == input.length) {
            if (new Solution().maxWidthRamp(input) != expected(input)) throw new AssertionError(java.util.Arrays.toString(input));
            return;
        }
        for (int value = 1; value <= 3; value++) {
            input[index] = value;
            enumerate(input, index + 1);
        }
    }

    public static void main(String[] args) {
        for (int length = 2; length <= 7; length++) {
            enumerate(new int[length], 0);
        }
    }
}
