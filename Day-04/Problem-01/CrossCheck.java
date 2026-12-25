import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(307);
        for(int trial=0;trial<3000;trial++){
            int n=1+random.nextInt(20),k=1+random.nextInt(n);StringBuilder b=new StringBuilder();for(int i=0;i<n;i++)b.append(random.nextBoolean()?'B':'W');String a=b.toString();int expected=k;for(int i=0;i+k<=n;i++){int white=0;for(int j=i;j<i+k;j++)if(a.charAt(j)=='W')white++;expected=Math.min(expected,white);}check(s.minimumRecolors(a,k)==expected,a+" / "+k);
        }
        System.out.println("PASS fixed recolor window cross-check (3000 cases)");
    }
}
