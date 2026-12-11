class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int[] skyline = new int[heights.length];
        int[] visible = new int[heights.length];
        int size = 0;
        for (int i = heights.length - 1; i >= 0; i--) {
            while (size > 0 && skyline[size - 1] < heights[i]) {
                size--;
                visible[i]++;
            }
            if (size > 0) visible[i]++;
            skyline[size++] = heights[i];
        }
        return visible;
    }
}
