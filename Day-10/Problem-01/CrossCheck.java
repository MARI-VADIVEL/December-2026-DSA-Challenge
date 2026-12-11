class CrossCheck {
    static int[] expected(int[] input) {
        int[] answer = input.clone();
        for (int i = 0; i < input.length; i++) {
            for (int j = i + 1; j < input.length; j++) {
                if (input[j] <= input[i]) {
                    answer[i] -= input[j];
                    break;
                }
            }
        }
        return answer;
    }

    static void enumerate(int[] input, int index) {
        if (index == input.length) {
            if (!java.util.Arrays.equals(new Solution().finalPrices(input), expected(input))) throw new AssertionError(java.util.Arrays.toString(input));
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
