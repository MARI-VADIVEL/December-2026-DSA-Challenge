class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        int[] history = new int[1000];
        java.util.Random random = new java.util.Random(933);
        RecentCounter counter = new RecentCounter();
        int time = 0;
        for (int i = 0; i < history.length; i++) {
            time += 1 + random.nextInt(100);
            history[i] = time;
            int expected = 0;
            for (int j = 0; j <= i; j++) {
                if (history[j] >= time - 3000) expected++;
            }
            check(counter.ping(time) == expected);
        }
    }
}
