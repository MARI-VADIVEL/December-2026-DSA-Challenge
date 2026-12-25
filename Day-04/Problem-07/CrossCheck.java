import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(313);
        for(int trial=0;trial<3000;trial++){
            int n=1+random.nextInt(20);int[] a=new int[n];for(int i=0;i<n;i++)a[i]=1+random.nextInt(15);long k=1+random.nextInt(2000),expected=0;for(int l=0;l<n;l++){long sum=0;for(int r=l;r<n;r++){sum+=a[r];if(sum*(r-l+1)<k)expected++;}}check(s.countSubarrays(a,k)==expected,Arrays.toString(a)+" / "+k);
        }
        System.out.println("PASS score-bounded subarrays cross-check (3000 cases)");
    }
}
