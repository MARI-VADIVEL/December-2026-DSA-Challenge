import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        String[] options = {"a==b","b==c","a==c","a!=b","b!=c","a!=c"};
        for (int mask = 1; mask < 64; mask++) {
            List<String> equations = new ArrayList<>();
            for (int i = 0; i < options.length; i++)
                if ((mask & (1 << i)) != 0) equations.add(options[i]);
            boolean possible = false;
            for (int code = 0; code < 27; code++) {
                int[] values = {code % 3, code / 3 % 3, code / 9};
                boolean valid = true;
                for (String e : equations) {
                    boolean equal = values[e.charAt(0)-'a'] == values[e.charAt(3)-'a'];
                    valid &= equal == (e.charAt(1) == '=');
                }
                possible |= valid;
            }
            if (s.equationsPossible(equations.toArray(String[]::new)) != possible) throw new AssertionError(mask);
        }
    }
}
