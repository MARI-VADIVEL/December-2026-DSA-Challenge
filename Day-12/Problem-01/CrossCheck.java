class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int a = 1; a <= 8; a++) {
            for (int b = 1; b <= 8; b++) {
                int[] input = {a, b, a};
                int sum = 0;
                for (int mask = 0; mask < 8; mask++) {
                    int xor = 0;
                    for (int i = 0; i < input.length; i++) {
                        if ((mask & (1 << i)) != 0) xor ^= input[i];
                    }
                    sum += xor;
                }
                if (s.subsetXORSum(input) != sum) throw new AssertionError(a + "," + b);
            }
        }
    }
}
