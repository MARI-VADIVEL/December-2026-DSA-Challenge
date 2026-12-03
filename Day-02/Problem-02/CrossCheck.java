class CrossCheck {
    public static void main(String[] args) {
        Solution solution = new Solution();
        for (int value = 0; value < 1000; value++) {
            String digits = String.format(java.util.Locale.ROOT, "%03d", value);
            boolean expected = true;
            for (int index = 0; index < digits.length(); index++) {
                int actual = 0;
                for (char digit : digits.toCharArray()) if (digit == '0' + index) actual++;
                if (actual != digits.charAt(index) - '0') expected = false;
            }
            if (solution.digitCount(digits) != expected) throw new AssertionError(digits);
        }
    }
}
