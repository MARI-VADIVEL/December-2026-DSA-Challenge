import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(312);
        for(int trial=0;trial<3000;trial++){
            int n=3+random.nextInt(20);StringBuilder b=new StringBuilder();for(int i=0;i<n;i++)b.append("abc".charAt(random.nextInt(3)));String a=b.toString();int total=0;for(int l=0;l<n;l++){int mask=0;for(int r=l;r<n;r++){mask|=1<<(a.charAt(r)-'a');if(mask==7)total++;}}check(s.numberOfSubstrings(a)==total,a);
        }
        System.out.println("PASS substring coverage cross-check (3000 cases)");
    }
}
