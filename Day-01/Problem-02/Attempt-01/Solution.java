import java.util.HashSet;

class Solution {
    public int findMaxK(int[] nums) {
        int n = nums.length;
        int max = -1;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int num : nums) {
            if (num > 0) {
                if (set.contains(-num)) {
                    if (num > max) {
                        max = num;
                    }
                }
            }
        }
        return max;
    }
}
