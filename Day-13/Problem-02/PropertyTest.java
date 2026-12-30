import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("multiset subset counts");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int a=1; a<=9; a++) for (int b=1; a+b<=10; b++) {
            int[] input=new int[a+b];
            Arrays.fill(input,0,a,1);
            Set<Integer> seen=new HashSet<>();
            for (List<Integer> row:s.subsetsWithDup(input)) {
                int x=Collections.frequency(row,1), y=Collections.frequency(row,0);
                check(x<=a && y<=b && x+y==row.size());
                check(seen.add(11*x+y));
            }
            check(seen.size()==(a+1)*(b+1));
        }
    }
}
