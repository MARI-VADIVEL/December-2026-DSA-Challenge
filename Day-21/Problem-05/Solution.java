import java.util.*;
class Solution {
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses,(a,b)->Integer.compare(a[1],b[1]));
        PriorityQueue<Integer> heap=new PriorityQueue<>(Collections.reverseOrder());
        int time=0;
        for(int[] c:courses){time+=c[0];heap.offer(c[0]);if(time>c[1])time-=heap.poll();}
        return heap.size();
    }
}
