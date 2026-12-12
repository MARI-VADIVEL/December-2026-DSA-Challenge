class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        for (int n = 1; n <= 8; n++) {
            for (int mask = 0; mask < (1 << n); mask++) {
                StringBuilder seats = new StringBuilder();
                for (int i = 0; i < n; i++) seats.append((mask & (1 << i)) == 0 ? 'R' : 'D');
                String original = seats.toString();
                while (seats.indexOf("R") >= 0 && seats.indexOf("D") >= 0) {
                    char actor = seats.charAt(0);
                    seats.deleteCharAt(0);
                    seats.deleteCharAt(seats.indexOf(actor == 'R' ? "D" : "R"));
                    seats.append(actor);
                }
                String expected = seats.charAt(0) == 'R' ? "Radiant" : "Dire";
                check(new Solution().predictPartyVictory(original).equals(expected));
            }
        }
    }
}
