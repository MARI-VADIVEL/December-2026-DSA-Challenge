import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static int[] sample(Random r){int mask=1+r.nextInt(255);return java.util.stream.IntStream.rangeClosed(1,8).filter(i->(mask&(1<<(i-1)))!=0).toArray();}static long walk(int[] a,int[] b,int i){if(i==a.length)return 0;long best=walk(a,b,i+1);int j=Arrays.binarySearch(b,a[i]);if(j>=0)best=Math.max(best,walk(b,a,j+1));return a[i]+best;}
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(306);
        for(int trial=0;trial<3000;trial++){
            int[] a=sample(random),b=sample(random);long expected=Math.max(walk(a,b,0),walk(b,a,0));check(s.maxSum(a,b)==expected%1000000007L,Arrays.toString(a)+" / "+Arrays.toString(b));
        }
        System.out.println("PASS maximum score cross-check (3000 cases)");
    }
}
