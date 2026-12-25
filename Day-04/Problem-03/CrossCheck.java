import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(309);
        for(int trial=0;trial<3000;trial++){
            int n=1+random.nextInt(15),m=1+random.nextInt(n);int[] a=new int[n],g=new int[n];for(int i=0;i<n;i++){a[i]=random.nextInt(12);g[i]=random.nextInt(2);}int expected=0;for(int start=0;start+m<=n;start++){int sum=0;for(int i=0;i<n;i++)if(g[i]==0||i>=start&&i<start+m)sum+=a[i];expected=Math.max(expected,sum);}check(s.maxSatisfied(a,g,m)==expected,Arrays.toString(a)+" "+Arrays.toString(g));
        }
        System.out.println("PASS bookstore interval cross-check (3000 cases)");
    }
}
