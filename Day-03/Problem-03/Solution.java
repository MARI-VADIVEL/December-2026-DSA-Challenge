class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        int left = 0, best = 0;
        for (int right = 0; right < nums2.length; right++) {
            while (left < nums1.length && nums1[left] > nums2[right]) left++;
            if (left == nums1.length) break;
            if (left <= right) best = Math.max(best, right - left);
        }
        return best;
    }
}
