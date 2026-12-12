class CapacityTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        RecentCounter counter = new RecentCounter();
        for (int t = 1; t < 10000; t++) {
            check(counter.ping(t) == Math.min(t, 3001));
        }
        check(counter.ping(1000000000) == 1);
    }
}
