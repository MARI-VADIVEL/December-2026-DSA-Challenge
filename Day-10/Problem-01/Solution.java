class Solution {
    public int[] finalPrices(int[] prices) {
        int[] result = prices.clone();
        int[] waiting = new int[prices.length];
        int size = 0;
        for (int i = 0; i < prices.length; i++) {
            while (size > 0 && prices[waiting[size - 1]] >= prices[i]) {
                result[waiting[--size]] -= prices[i];
            }
            waiting[size++] = i;
        }
        return result;
    }
}
