// AI-assisted Java 17 reference solution.
class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
        }
        int target = counts[s.charAt(0) - 'a'];
        for (int count : counts) {
            if (count > 0 && count != target) return false;
        }
        return true;
    }
}
