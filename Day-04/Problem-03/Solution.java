class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int baseline = 0, gain = 0, bestGain = 0;
        for (int right = 0; right < customers.length; right++) {
            if (grumpy[right] == 0) baseline += customers[right];
            else gain += customers[right];
            int leaving = right - minutes;
            if (leaving >= 0 && grumpy[leaving] == 1) gain -= customers[leaving];
            if (right >= minutes - 1) bestGain = Math.max(bestGain, gain);
        }
        return baseline + bestGain;
    }
}
