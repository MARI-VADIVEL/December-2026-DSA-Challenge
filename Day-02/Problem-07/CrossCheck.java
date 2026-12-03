class CrossCheck {
    public static void main(String[] args) {
        Solution solution = new Solution();
        for (int mask = 0; mask < 256; mask++) {
            StringBuilder corridor = new StringBuilder();
            for (int i = 0; i < 8; i++) corridor.append((mask & (1 << i)) == 0 ? 'P' : 'S');
            int ways = 0;
            for (int cuts = 0; cuts < 128; cuts++) {
                int seats = 0;
                boolean valid = true;
                for (int i = 0; i < 8; i++) {
                    if (corridor.charAt(i) == 'S') seats++;
                    if (i == 7 || (cuts & (1 << i)) != 0) {
                        if (seats != 2) valid = false;
                        seats = 0;
                    }
                }
                if (valid) ways++;
            }
            if (solution.numberOfWays(corridor.toString()) != ways) throw new AssertionError(corridor);
        }
    }
}
