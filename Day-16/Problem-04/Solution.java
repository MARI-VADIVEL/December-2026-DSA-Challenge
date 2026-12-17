import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    private record Pair(int row, int col, long sum) {}

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<Pair> heads = new PriorityQueue<>(Comparator.comparingLong(Pair::sum));
        for (int row = 0; row < Math.min(k, nums1.length); row++) {
            heads.add(new Pair(row, 0, (long) nums1[row] + nums2[0]));
        }
        List<List<Integer>> result = new ArrayList<>(k);
        while (result.size() < k) {
            Pair head = heads.remove();
            int row = head.row();
            result.add(List.of(nums1[row], nums2[head.col()]));
            int col = head.col() + 1;
            if (col < nums2.length) {
                heads.add(new Pair(row, col, (long) nums1[row] + nums2[col]));
            }
        }
        return result;
    }
}
