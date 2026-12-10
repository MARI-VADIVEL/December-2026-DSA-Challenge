class CrossCheck {
    public static void main(String[] args) {
        Solution solution = new Solution();
        for (int a = -4; a <= 4; a++) {
            for (int b = -4; b <= 4; b++) {
                for (int c = -4; c <= 4; c++) {
                    String x = Integer.toString(a);
                    String y = Integer.toString(b);
                    String z = Integer.toString(c);
                    if (solution.evalRPN(new String[]{x,y,"-",z,"*"}) != (a-b)*c)
                        throw new AssertionError("Left subtree");
                    if (solution.evalRPN(new String[]{x,y,z,"*","-"}) != a-b*c)
                        throw new AssertionError("Right subtree");
                }
            }
        }
    }
}
