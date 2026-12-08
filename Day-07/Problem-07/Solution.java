import java.util.*;

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) order[i] = i;
        Arrays.sort(order, Comparator.comparingInt(i -> queries[i]));
        PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1] - a[0]));
        int[] answer = new int[queries.length];
        int next = 0;
        for (int index : order) {
            int point = queries[index];
            while (next < intervals.length && intervals[next][0] <= point) heap.add(intervals[next++]);
            while (!heap.isEmpty() && heap.peek()[1] < point) heap.remove();
            answer[index] = heap.isEmpty() ? -1 : heap.peek()[1] - heap.peek()[0] + 1;
        }
        return answer;
    }
}
