class CrossCheck {
    static String decodeOriginal(String text) {
        var values = java.util.Map.of("amp", "&", "lt", "<", "gt", ">", "quot", "\"", "apos", "'", "frasl", "/");
        var matcher = java.util.regex.Pattern.compile("&(amp|lt|gt|quot|apos|frasl);").matcher(text);
        return matcher.replaceAll(match -> values.get(match.group(1)));
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] pieces = {"&amp;", "&lt;", "&quot;", "&apos;", "&gt;", "&frasl;", "&", ";", "lt;", " x "};
        for (String a : pieces) for (String b : pieces) for (String c : pieces) {
            String text = a + b + c;
            String expected = decodeOriginal(text);
            if (!expected.equals(solution.entityParser(text))) throw new AssertionError(text);
        }
    }
}
