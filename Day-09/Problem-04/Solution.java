class Solution {
    public String removeDuplicates(String s, int k) {
        char[] letters = new char[s.length()];
        int[] run = new int[s.length()];
        int size = 0;
        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            letters[size] = letter;
            run[size] = size > 0 && letters[size - 1] == letter ? run[size - 1] + 1 : 1;
            size++;
            if (run[size - 1] == k) {
                size -= k;
            }
        }
        return new String(letters, 0, size);
    }
}
