import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static int brute(int[] a){int best=a.length;for(int l=0;l<=a.length;l++)for(int r=l;r<=a.length;r++){int prev=-1;boolean ok=true;for(int i=0;i<a.length;i++){if(i>=l&&i<r)continue;if(a[i]<prev){ok=false;break;}prev=a[i];}if(ok)best=Math.min(best,r-l);}return best;}
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(305);
        for(int trial=0;trial<3000;trial++){
            int[] a=new int[1+random.nextInt(12)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(8);check(s.findLengthOfShortestSubarray(a)==brute(a),Arrays.toString(a));
        }
        System.out.println("PASS shortest removal cross-check (3000 cases)");
    }
}
