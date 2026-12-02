// AI-assisted Java 17 reference solution.
class Solution {
    public int minSteps(String s, String t) {
        int[] balance = new int[26];
        for (int i = 0; i < s.length(); i++) {
            balance[s.charAt(i) - 'a']++;
            balance[t.charAt(i) - 'a']--;
        }
        int steps = 0;
        for (int difference : balance) steps += Math.max(0, difference);
        return steps;
    }
}
