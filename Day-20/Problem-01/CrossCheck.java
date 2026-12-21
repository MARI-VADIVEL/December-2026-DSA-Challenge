import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        Random random = new Random(1184);
        for (int n = 1; n <= 12; n++) {
            int[] distances = random.ints(n, 0, 10).toArray();
            for (int start = 0; start < n; start++) {
                for (int end = 0; end < n; end++) {
                    int forward = 0;
                    int backward = 0;
                    for (int stop = start; stop != end; stop = (stop + 1) % n)
                        forward += distances[stop];
                    for (int stop = end; stop != start; stop = (stop + 1) % n)
                        backward += distances[stop];
                    if (s.distanceBetweenBusStops(distances,start,end) != Math.min(forward,backward))
                        throw new AssertionError();
                }
            }
        }
    }
}
