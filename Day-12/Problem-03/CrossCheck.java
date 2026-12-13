class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        String row = "0";
        for (int n = 1; n <= 10; n++) {
            StringBuilder next = new StringBuilder();
            for (int i = 0; i < row.length(); i++) {
                char symbol = row.charAt(i);
                if (s.kthGrammar(n, i + 1) != symbol - '0') throw new AssertionError(n + "," + i);
                next.append(symbol == '0' ? "01" : "10");
            }
            row = next.toString();
        }
    }
}
