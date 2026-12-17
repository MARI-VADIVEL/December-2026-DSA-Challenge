import java.util.Random;

class CrossCheck {
    public static void main(String[] args) {
        SeatManager seats = new SeatManager(19);
        boolean[] used = new boolean[20];
        Random rng = new Random(1845);
        for (int i = 0; i < 2000; i++) {
            int free = 1;
            while (free <= 19 && used[free]) free++;
            int pick = 1 + rng.nextInt(19);
            if (used[pick] && (free > 19 || rng.nextBoolean())) {
                seats.unreserve(pick);
                used[pick] = false;
            } else if (free <= 19) {
                if (seats.reserve() != free) throw new AssertionError(i);
                used[free] = true;
            }
        }
    }

}
