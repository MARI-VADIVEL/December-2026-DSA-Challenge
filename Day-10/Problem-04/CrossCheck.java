class CrossCheck {
    static int expected(int[] input) {
        long sum = 0;
        for (int i = 0; i < input.length; i++) {
            int minimum = input[i];
            for (int j = i; j < input.length; j++) {
                minimum = Math.min(minimum, input[j]);
                sum += minimum;
            }
        }
        return (int) (sum % 1_000_000_007L);
    }

    static void enumerate(int[] input, int index) {
        if (index == input.length) {
            if (new Solution().sumSubarrayMins(input) != expected(input)) throw new AssertionError(java.util.Arrays.toString(input));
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
