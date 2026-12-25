import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(311);
        for(int trial=0;trial<3000;trial++){
            int n=1+random.nextInt(20),k=1+random.nextInt(n);int[] a=new int[n];for(int i=0;i<n;i++)a[i]=1+random.nextInt(5);int best=0;for(int start=0;start<n;start++){Map<Integer,Integer> counts=new HashMap<>();for(int end=start;end<n;end++){if(counts.merge(a[end],1,Integer::sum)>k)break;best=Math.max(best,end-start+1);}}check(s.maxSubarrayLength(a,k)==best,Arrays.toString(a)+" / "+k);
        }
        System.out.println("PASS frequency-capped window cross-check (3000 cases)");
    }
}
