// AI-assisted Java 17 reference solution.
class Solution {
    public int minimumLength(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right && s.charAt(left) == s.charAt(right)) {
            char end = s.charAt(left);
            while (left <= right && s.charAt(left) == end) left++;
            while (left <= right && s.charAt(right) == end) right--;
        }
        return right - left + 1;
    }
}
