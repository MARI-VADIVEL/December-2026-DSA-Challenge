class EdgeTests {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        RecentCounter counter = new RecentCounter();
        check(counter.ping(10) == 1);
        check(counter.ping(3010) == 2);
        check(counter.ping(3011) == 2);
        check(counter.ping(10000) == 1);
    }
}
