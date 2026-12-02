// Offline practice: javac Main.java Solution.java && java Main
// Input: n followed by n words
// Example: 4 ax ay by bz
// One valid output: 2
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        String[] ideas = new String[n];
        for (int i = 0; i < n; i++) ideas[i] = input.next();
        Solution solver = new Solution();
        System.out.println(solver.distinctNames(ideas));
    }
}
