class Solution {
    public boolean canChange(String start, String target) {
        int i = 0, j = 0, n = start.length();
        while (true) {
            while (i < n && start.charAt(i) == '_') i++;
            while (j < n && target.charAt(j) == '_') j++;
            if (i == n || j == n) return i == j;
            char piece = start.charAt(i);
            if (piece != target.charAt(j)) return false;
            if ((piece == 'L' && i < j) || (piece == 'R' && i > j)) return false;
            i++;
            j++;
        }
    }
}
