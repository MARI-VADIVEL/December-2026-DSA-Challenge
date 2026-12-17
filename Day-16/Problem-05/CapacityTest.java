class CapacityTest {
    public static void main(String[] args) {
        MedianFinder finder = new MedianFinder();
        for (int i = 0; i < 25000; i++) {
            finder.addNum(i);
            if (finder.findMedian() != i / 2.0) throw new AssertionError(i);
        }
    }

}
