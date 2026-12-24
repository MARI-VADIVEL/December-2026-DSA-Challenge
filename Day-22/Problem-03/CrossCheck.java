class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    private static int count(String s,int i){
        if(i==s.length())return 1;
        if(s.charAt(i)=='0')return 0;
        int result=count(s,i+1);
        if(i+1<s.length()){
            int pair=Integer.parseInt(s.substring(i,i+2));
            if(pair>=10 && pair<=26)result+=count(s,i+2);
        }
        return result;
    }
    private static void enumerate(char[] a,int i){
        if(i==a.length){String s=new String(a);check(new Solution().numDecodings(s)==count(s,0),s);return;}
        for(char c='0';c<='9';c++){a[i]=c;enumerate(a,i+1);}
    }
    public static void main(String[] args){
        for(int n=1;n<=5;n++)enumerate(new char[n],0);
        System.out.println("PASS decoding exhaustive recursive oracle");
    }
}
