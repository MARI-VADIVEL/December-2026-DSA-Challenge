import java.util.Random;

class CrossCheck {
    public static void main(String[] args) {
        Random rng = new Random(1642);
        Solution s = new Solution();
        for (int trial = 0; trial < 900; trial++) {
            int[] h = new int[8];
            for (int i = 0; i < h.length; i++) h[i] = 1 + rng.nextInt(10);
            int bricks = rng.nextInt(11);
            int ladders = rng.nextInt(4);
            if (s.furthestBuilding(h,bricks,ladders) != reach(h,0,bricks,ladders)) throw new AssertionError(trial);
        }
    }
    static int reach(int[] h, int i, int bricks, int ladders) {
        if (i + 1 == h.length) return i;
        int cost = h[i + 1] - h[i];
        if (cost <= 0) return reach(h,i+1,bricks,ladders);
        int best = i;
        if (cost <= bricks) best = reach(h,i+1,bricks-cost,ladders);
        if (ladders > 0) best = Math.max(best, reach(h,i+1,bricks,ladders-1));
        return best;
    }
}
