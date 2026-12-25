import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static String sentence(Random r){StringJoiner j=new StringJoiner(" ");int n=1+r.nextInt(8);String[] words={"a","b","A","cat"};for(int i=0;i<n;i++)j.add(words[r.nextInt(words.length)]);return j.toString();} static boolean brute(String x,String y){String[] a=x.split(" "),b=y.split(" ");if(a.length>b.length)return brute(y,x);int gap=b.length-a.length;for(int start=0;start<=a.length;start++){boolean ok=true;for(int i=0;i<a.length;i++)if(!a[i].equals(b[i+(i<start?0:gap)])){ok=false;break;}if(ok)return true;}return false;}
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(303);
        for(int trial=0;trial<3000;trial++){
            String a=sentence(random),b=sentence(random);check(s.areSentencesSimilar(a,b)==brute(a,b),a+" / "+b);check(s.areSentencesSimilar(b,a)==brute(a,b),"symmetry");
        }
        System.out.println("PASS sentence insertion cross-check (3000 cases)");
    }
}
