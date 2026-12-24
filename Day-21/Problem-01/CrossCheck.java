class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    private static boolean possible(int[] bills, int i, int fives, int tens) {
        if (i == bills.length) return true;
        if (bills[i] == 5) return possible(bills, i+1, fives+1, tens);
        if (bills[i] == 10) return fives > 0 && possible(bills, i+1, fives-1, tens+1);
        return (tens > 0 && fives > 0 && possible(bills, i+1, fives-1, tens-1))
            || (fives >= 3 && possible(bills, i+1, fives-3, tens));
    }
    private static void enumerate(int[] a, int i) {
        if (i == a.length) { check(new Solution().lemonadeChange(a) == possible(a,0,0,0), java.util.Arrays.toString(a)); return; }
        for (int v : new int[]{5,10,20}) { a[i] = v; enumerate(a,i+1); }
    }
    public static void main(String[] args) {
        for (int n=1;n<=8;n++) enumerate(new int[n],0);
        System.out.println("PASS lemonade exhaustive change search");
    }
}
