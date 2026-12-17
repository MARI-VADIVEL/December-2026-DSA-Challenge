class EdgeTests {
    public static void main(String[] args) {
        MedianFinder finder = new MedianFinder();
        finder.addNum(-3);
        if (finder.findMedian() != -3) throw new AssertionError("Single");
        finder.addNum(2);
        if (finder.findMedian() != -0.5) throw new AssertionError("Fraction");
        finder.addNum(2);
        if (finder.findMedian() != 2) throw new AssertionError("Tie");
    }

}
