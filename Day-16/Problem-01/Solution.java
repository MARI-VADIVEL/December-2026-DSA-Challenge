import java.util.PriorityQueue;

class KthLargest {
    private final int k;
    private final PriorityQueue<Integer> largest = new PriorityQueue<>();

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int value : nums) keep(value);
    }

    public int add(int val) {
        keep(val);
        return largest.element();
    }

    private void keep(int value) {
        if (largest.size() < k) {
            largest.add(value);
        } else if (value > largest.element()) {
            largest.remove();
            largest.add(value);
        }
    }
}
