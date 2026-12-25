import java.util.*;
class CrossCheck {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();Random random=new Random(308);
        for(int trial=0;trial<3000;trial++){
            int num=1+random.nextInt(1000000000),k=1+random.nextInt(Integer.toString(num).length());String a=Integer.toString(num);int expected=0;for(int i=0;i+k<=a.length();i++){long d=Long.parseLong(a.substring(i,i+k));if(d!=0&&num%d==0)expected++;}check(s.divisorSubstrings(num,k)==expected,num+" / "+k);
        }
        System.out.println("PASS digit window cross-check (3000 cases)");
    }
}
