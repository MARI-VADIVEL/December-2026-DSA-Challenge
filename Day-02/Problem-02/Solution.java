// AI-assisted Java 17 reference solution.
class Solution {
    public boolean digitCount(String num) {
        int[] counts = new int[10];
        for (int i = 0; i < num.length(); i++) {
            counts[num.charAt(i) - '0']++;
        }
        for (int i = 0; i < num.length(); i++) {
            if (num.charAt(i) - '0' != counts[i]) return false;
        }
        return true;
    }
}
