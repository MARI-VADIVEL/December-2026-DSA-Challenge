class Solution {
    public String makeGood(String s) {
        StringBuilder kept = new StringBuilder();
        for (char letter : s.toCharArray()) {
            int last = kept.length() - 1;
            if (last >= 0 && Math.abs(kept.charAt(last) - letter) == 'a' - 'A') {
                kept.setLength(last);
            } else {
                kept.append(letter);
            }
        }
        return kept.toString();
    }
}
