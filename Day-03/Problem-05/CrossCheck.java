import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    static String board(Random r){StringBuilder b=new StringBuilder();for(int i=0;i<6;i++)b.append("LR_".charAt(r.nextInt(3)));return b.toString();}static boolean bfs(String a,String target){Set<String> seen=new HashSet<>();ArrayDeque<String> q=new ArrayDeque<>();q.add(a);seen.add(a);while(!q.isEmpty()){String cur=q.remove();if(cur.equals(target))return true;for(int i=0;i<cur.length();i++){char c=cur.charAt(i);int j=c=='L'?i-1:c=='R'?i+1:-1;if(j<0||j>=cur.length()||cur.charAt(j)!='_')continue;char[] next=cur.toCharArray();next[i]='_';next[j]=c;String v=new String(next);if(seen.add(v))q.add(v);}}return false;}
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(304);
        for(int trial=0;trial<3000;trial++){
            String a=board(random),b=board(random);check(s.canChange(a,b)==bfs(a,b),a+" / "+b);
        }
        System.out.println("PASS piece movement cross-check (3000 cases)");
    }
}
