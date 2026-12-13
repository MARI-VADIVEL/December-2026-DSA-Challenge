class Solution {
    public char kthCharacter(long k, int[] operations) {
        long index = k - 1;
        int shifts = 0;
        for (int step = 0; index != 0; step++) {
            if ((index & 1L) != 0) {
                shifts += operations[step];
            }
            index >>>= 1;
        }
        return (char) ('a' + shifts % 26);
    }
}
