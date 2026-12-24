class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    // Calculate a single entry recursively from its defining equations.
    private static int value(int i){
        if(i<=1)return i;
        int half=i/2;
        if(i%2==0)return value(half);
        return value(half)+value(half+1);
    }
    public static void main(String[] args){
        int maximum=0;
        for(int n=0;n<=100;n++){
            maximum=Math.max(maximum,value(n));
            check(new Solution().getMaximumGenerated(n)==maximum,"n="+n);
        }
        System.out.println("PASS generated array across all allowed n");
    }
}
