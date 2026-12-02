// AI-assisted Java 17 reference solution.
class Solution {
    public int numberOfWays(String corridor) {
        final int mod = 1_000_000_007;
        long ways = 1;
        int seats = 0;
        int previousSeat = -1;
        for (int i = 0; i < corridor.length(); i++) {
            if (corridor.charAt(i) != 'S') continue;
            seats++;
            if (seats > 1 && seats % 2 == 1) {
                ways = ways * (i - previousSeat) % mod;
            }
            previousSeat = i;
        }
        return seats > 0 && seats % 2 == 0 ? (int) ways : 0;
    }
}
