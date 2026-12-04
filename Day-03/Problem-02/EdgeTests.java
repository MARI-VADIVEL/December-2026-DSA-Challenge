class EdgeTests {

    static boolean partition(Solution s, int[] input) {
        int[] expected = input.clone();
        int[] actual = s.sortArrayByParity(input);
        boolean oddSeen = false;
        for (int value : actual) {
            if (value % 2 != 0) oddSeen = true;
            else if (oddSeen) return false;
        }
        java.util.Arrays.sort(expected);
        int[] sorted = actual.clone();
        java.util.Arrays.sort(sorted);
        return java.util.Arrays.equals(expected, sorted);
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(partition(s, new int[]{3,2,0}))) throw new AssertionError("Case 1");
        if (!(partition(s, new int[]{1,1,3}))) throw new AssertionError("Case 2");
        if (!(partition(s, new int[]{0}))) throw new AssertionError("Case 3");
        if (!(partition(s, new int[]{4,2,4,1,2,1}))) throw new AssertionError("Case 4");
    }
}
