class EdgeTests {
    public static void main(String[] args) {
        KthLargest empty = new KthLargest(1, new int[]{});
        if (empty.add(-4) != -4 || empty.add(-8) != -4) throw new AssertionError("Empty start");
        KthLargest ties = new KthLargest(3, new int[]{5,5});
        if (ties.add(1) != 1 || ties.add(5) != 5) throw new AssertionError("Repeated ranks");
    }

}
