class Solution {
    public String reversePrefix(String word, char ch) {
        int right = word.indexOf(ch);
        if (right < 1) return word;
        char[] letters = word.toCharArray();
        for (int left = 0; left < right; left++, right--) {
            char saved = letters[left];
            letters[left] = letters[right];
            letters[right] = saved;
        }
        return new String(letters);
    }
}
