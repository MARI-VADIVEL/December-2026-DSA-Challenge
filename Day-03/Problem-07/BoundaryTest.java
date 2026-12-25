import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        int[] a=new int[100000];long total=0;for(int i=0;i<a.length;i++){a[i]=9900001+i;total+=a[i];}check(s.maxSum(a,a.clone())==total%1000000007L,"shared values counted once and long sum");int[] b={1,2,3};check(s.maxSum(a,b)==total%1000000007L,"disjoint long path");
        System.out.println("PASS maximum score boundaries");
    }
}
