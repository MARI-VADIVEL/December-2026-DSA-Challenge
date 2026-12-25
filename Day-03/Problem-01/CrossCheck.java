import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static String word(Random r,int n,String alphabet){StringBuilder b=new StringBuilder();for(int i=0;i<n;i++)b.append(alphabet.charAt(r.nextInt(alphabet.length())));return b.toString();}
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(300);
        for(int trial=0;trial<3000;trial++){
            String w = word(random, 1+random.nextInt(30), "abc"); char c="abcd".charAt(random.nextInt(4)); int pos=w.indexOf(c); String expected=pos<0?w:new StringBuilder(w.substring(0,pos+1)).reverse()+w.substring(pos+1); check(s.reversePrefix(w,c).equals(expected),w+" / "+c);
        }
        System.out.println("PASS prefix reversal cross-check (3000 cases)");
    }
}
