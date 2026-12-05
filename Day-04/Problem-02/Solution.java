class Solution {
    public int divisorSubstrings(int num, int k) {
        long place = 1;
        for (int digit = 1; digit < k; digit++) place *= 10;
        long modulus = place * 10;
        int count = 0;
        for (int prefix = num; prefix >= place; prefix /= 10) {
            long value = prefix % modulus;
            if (value != 0 && num % value == 0) count++;
        }
        return count;
    }
}
