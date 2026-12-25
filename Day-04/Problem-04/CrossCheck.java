import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(310);
        for(int trial=0;trial<3000;trial++){
            int n=1+random.nextInt(20),k=1+random.nextInt(n);int[] a=new int[n];for(int i=0;i<n;i++)a[i]=1+random.nextInt(12);long expected=0;for(int start=0;start+k<=n;start++){Set<Integer> set=new HashSet<>();long sum=0;for(int j=start;j<start+k;j++){set.add(a[j]);sum+=a[j];}if(set.size()==k)expected=Math.max(expected,sum);}check(s.maximumSubarraySum(a,k)==expected,Arrays.toString(a)+" / "+k);
        }
        System.out.println("PASS distinct window sums cross-check (3000 cases)");
    }
}
