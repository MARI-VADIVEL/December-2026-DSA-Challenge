class CrossCheck {
    // Enumerate legal operations independently of the greedy validator.
    static void enumerate(String unread, String stack, String output, java.util.Set<String> legal) {
        if (unread.isEmpty() && stack.isEmpty()) legal.add(output);
        if (!unread.isEmpty()) enumerate(unread.substring(1), unread.charAt(0) + stack, output, legal);
        if (!stack.isEmpty()) enumerate(unread, stack.substring(1), output + stack.charAt(0), legal);
    }

    static void permutations(String prefix, String rest, java.util.Set<String> legal) {
        if (rest.isEmpty()) {
            int[] order = prefix.chars().map(c -> c - '0').toArray();
            boolean actual = new Solution().validateStackSequences(new int[]{1,2,3,4}, order);
            if (actual != legal.contains(prefix)) throw new AssertionError(prefix);
        }
        for (int i = 0; i < rest.length(); i++) {
            permutations(prefix + rest.charAt(i), rest.substring(0, i) + rest.substring(i + 1), legal);
        }
    }

    public static void main(String[] args) {
        java.util.Set<String> legal = new java.util.HashSet<>();
        enumerate("1234", "", "", legal);
        permutations("", "1234", legal);
    }
}
