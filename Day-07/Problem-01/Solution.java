class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];
        for (int value : arr1) count[value]++;
        int write = 0;
        for (int value : arr2) {
            while (count[value] > 0) {
                arr1[write++] = value;
                count[value]--;
            }
        }
        for (int value = 0; value < count.length; value++) {
            for (int copy = 0; copy < count[value]; copy++) arr1[write++] = value;
        }
        return arr1;
    }
}
