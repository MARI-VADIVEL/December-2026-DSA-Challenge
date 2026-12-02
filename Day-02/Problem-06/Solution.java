// AI-assisted Java 17 reference solution.
class Solution {
    public String entityParser(String text) {
        String[] tokens = {"&amp;", "&quot;", "&apos;", "&lt;", "&gt;", "&frasl;"};
        char[] decoded = {'&', '"', '\'', '<', '>', '/'};
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            boolean matched = false;
            if (text.charAt(i) == '&') {
                for (int j = 0; j < tokens.length; j++) {
                    if (text.startsWith(tokens[j], i)) {
                        result.append(decoded[j]);
                        i += tokens[j].length();
                        matched = true;
                        break;
                    }
                }
            }
            if (!matched) result.append(text.charAt(i++));
        }
        return result.toString();
    }
}
