import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static void verify(int[] input,int[] out){check(input.length==out.length,"length");boolean odd=false;for(int v:out){if(v%2==1)odd=true;else check(!odd,"even after odd");}int[] a=input.clone(),b=out.clone();Arrays.sort(a);Arrays.sort(b);check(Arrays.equals(a,b),"multiset");}
    public static void main(String[] args){
        Solution s=new Solution();
        int[] a=new int[5000];for(int i=0;i<a.length;i++)a[i]=5000-i;int[] b=a.clone();verify(b,s.sortArrayByParity(a));Arrays.fill(a,4999);b=a.clone();verify(b,s.sortArrayByParity(a));Arrays.fill(a,0);b=a.clone();verify(b,s.sortArrayByParity(a));
        System.out.println("PASS parity partition boundaries");
    }
}
