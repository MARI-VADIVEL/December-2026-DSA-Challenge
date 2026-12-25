import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static void verify(int[] input,int[] out){check(input.length==out.length,"length");boolean odd=false;for(int v:out){if(v%2==1)odd=true;else check(!odd,"even after odd");}int[] a=input.clone(),b=out.clone();Arrays.sort(a);Arrays.sort(b);check(Arrays.equals(a,b),"multiset");}
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(301);
        for(int trial=0;trial<3000;trial++){
            int[] a=new int[1+random.nextInt(40)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(5001);int[] original=a.clone(),out=s.sortArrayByParity(a);verify(original,out);
        }
        System.out.println("PASS parity partition cross-check (3000 cases)");
    }
}
