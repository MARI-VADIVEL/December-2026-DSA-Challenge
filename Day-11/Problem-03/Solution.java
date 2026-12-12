import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public String predictPartyVictory(String senate) {
        Deque<Integer> radiant = new ArrayDeque<>();
        Deque<Integer> dire = new ArrayDeque<>();
        int seats = senate.length();
        for (int i = 0; i < seats; i++) {
            if (senate.charAt(i) == 'R') radiant.addLast(i);
            else dire.addLast(i);
        }
        while (!radiant.isEmpty() && !dire.isEmpty()) {
            int r = radiant.removeFirst();
            int d = dire.removeFirst();
            if (r < d) radiant.addLast(r + seats);
            else dire.addLast(d + seats);
        }
        return radiant.isEmpty() ? "Dire" : "Radiant";
    }
}
