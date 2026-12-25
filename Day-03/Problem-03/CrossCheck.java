import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static int[] descending(Random r){int[] a=new int[1+r.nextInt(20)];for(int i=0;i<a.length;i++)a[i]=1+r.nextInt(20);Arrays.sort(a);for(int i=0,j=a.length-1;i<j;i++,j--){int x=a[i];a[i]=a[j];a[j]=x;}return a;}
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(302);
        for(int trial=0;trial<3000;trial++){
            int[] a=descending(random),b=descending(random);int expected=0;for(int i=0;i<a.length;i++)for(int j=i;j<b.length;j++)if(a[i]<=b[j])expected=Math.max(expected,j-i);check(s.maxDistance(a,b)==expected,Arrays.toString(a)+" "+Arrays.toString(b));
        }
        System.out.println("PASS maximum distance cross-check (3000 cases)");
    }
}
