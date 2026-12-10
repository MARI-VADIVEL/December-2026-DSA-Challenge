class CounterScan {
    static int longest(String s) {
        return Math.max(scan(s, true), scan(s, false));
    }

    // Forward drops prefixes with extra closes. Backward drops suffixes with extra opens.
    private static int scan(String s, boolean forward) {
        int balance = 0;
        int length = 0;
        int best = 0;
        char opening = forward ? '(' : ')';
        for (int step = 0; step < s.length(); step++) {
            int i = forward ? step : s.length() - 1 - step;
            balance += s.charAt(i) == opening ? 1 : -1;
            length++;
            if (balance < 0) {
                balance = 0;
                length = 0;
            } else if (balance == 0) {
                best = Math.max(best, length);
            }
        }
        return best;
    }
}
