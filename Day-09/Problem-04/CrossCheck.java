class CrossCheck {
    static String erase(String input, int k) {
        for (int i = 0; i + k <= input.length(); i++) {
            String block = input.substring(i, i + k);
            if (block.equals(String.valueOf(input.charAt(i)).repeat(k))) {
                return erase(input.substring(0, i) + input.substring(i + k), k);
            }
        }
        return input;
    }

    static void visit(String input) {
        for (int k = 2; k <= 4; k++) {
            if (!input.isEmpty() && !new Solution().removeDuplicates(input,k).equals(erase(input,k)))
                throw new AssertionError(input + " k=" + k);
        }
        if (input.length() < 9) {
            visit(input + "a");
            visit(input + "b");
        }
    }

    public static void main(String[] args) {
        visit("");
    }
}
