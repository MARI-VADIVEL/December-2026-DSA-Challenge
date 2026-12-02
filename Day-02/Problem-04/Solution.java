// AI-assisted Java 17 reference solution.
class Solution {
    public boolean canConstruct(String s, int k) {
        if (k > s.length()) return false;
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
        }
        int odd = 0;
        for (int count : counts) odd += count % 2;
        return odd <= k;
    }
}
