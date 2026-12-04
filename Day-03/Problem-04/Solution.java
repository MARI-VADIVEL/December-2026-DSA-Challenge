class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        String[] a = sentence1.split(" ");
        String[] b = sentence2.split(" ");
        if (a.length > b.length) {
            String[] temp = a;
            a = b;
            b = temp;
        }
        int prefix = 0, suffix = 0;
        while (prefix < a.length && a[prefix].equals(b[prefix])) prefix++;
        while (suffix < a.length - prefix &&
                a[a.length - 1 - suffix].equals(b[b.length - 1 - suffix])) suffix++;
        return prefix + suffix == a.length;
    }
}
