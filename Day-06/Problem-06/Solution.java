class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            int used = 1, load = 0;
            for (int weight : weights) {
                if (load + weight > mid) {
                    used++;
                    load = 0;
                }
                load += weight;
            }
            if (used <= days) high = mid;
            else low = mid + 1;
        }
        return low;
    }
}
