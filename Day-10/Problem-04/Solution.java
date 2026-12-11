class Solution {
    public int sumSubarrayMins(int[] arr) {
        final long mod = 1_000_000_007L;
        int[] indices = new int[arr.length];
        int size = 0;
        long total = 0;
        for (int right = 0; right <= arr.length; right++) {
            while (size > 0 && (right == arr.length || arr[indices[size - 1]] >= arr[right])) {
                int middle = indices[--size];
                int left = size == 0 ? -1 : indices[size - 1];
                total = (total + (long) arr[middle] * (middle - left) * (right - middle)) % mod;
            }
            if (right < arr.length) indices[size++] = right;
        }
        return (int) total;
    }
}
