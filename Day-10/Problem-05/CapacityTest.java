class CapacityTest {
    public static void main(String[] args) {
        int[] heights = new int[100000];
        heights[0] = heights.length;
        for (int i = 1; i < heights.length; i++) heights[i] = i;
        int[] counts = new Solution().canSeePersonsCount(heights);
        if (counts[0] != heights.length - 1) throw new AssertionError("Full skyline");
        for (int i = 1; i < heights.length - 1; i++) {
            if (counts[i] != 1) throw new AssertionError("Neighbor at " + i);
        }
        if (counts[counts.length - 1] != 0) throw new AssertionError("Queue end");
    }
}
