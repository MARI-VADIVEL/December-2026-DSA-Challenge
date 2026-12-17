class EdgeTests {
    public static void main(String[] args) {
        SeatManager seats = new SeatManager(3);
        for (int i = 1; i <= 3; i++) if (seats.reserve() != i) throw new AssertionError(i);
        seats.unreserve(3);
        seats.unreserve(1);
        if (seats.reserve() != 1 || seats.reserve() != 3) throw new AssertionError("Release order");
    }

}
