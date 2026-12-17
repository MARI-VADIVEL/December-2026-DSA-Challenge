import java.util.PriorityQueue;

class SeatManager {
    private final PriorityQueue<Integer> returned = new PriorityQueue<>();
    private int next = 1;

    public SeatManager(int n) {
        // Valid reservations always stay within the supplied capacity.
    }

    public int reserve() {
        if (!returned.isEmpty()) return returned.remove();
        return next++;
    }

    public void unreserve(int seatNumber) {
        returned.add(seatNumber);
    }
}
