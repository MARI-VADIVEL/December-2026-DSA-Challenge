class CrossCheck {
    static int[] expected(int[] input) {
        int[] count = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            int tallestBetween = 0;
            for (int j = i + 1; j < input.length; j++) {
                if (tallestBetween < Math.min(input[i], input[j])) count[i]++;
                tallestBetween = Math.max(tallestBetween, input[j]);
            }
        }
        return count;
    }

    static void enumerate(int[] input, int index) {
        if (index == input.length) {
            if (!java.util.Arrays.equals(new Solution().canSeePersonsCount(input), expected(input))) throw new AssertionError(java.util.Arrays.toString(input));
            return;
        }
        for (int value = 1; value <= 7; value++) {
            boolean used = false;
            for (int i = 0; i < index; i++) used |= input[i] == value;
            if (used) continue;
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
