class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.evalRPN(new String[]{"8","3","-","2","*"}) == 10)) {
            throw new AssertionError("Operand order");
        }
        if (!(s.evalRPN(new String[]{"-7","3","/"}) == -2)) {
            throw new AssertionError("Negative division");
        }
        if (!(s.evalRPN(new String[]{"-11"}) == -11)) {
            throw new AssertionError("Single literal");
        }
    }
}
