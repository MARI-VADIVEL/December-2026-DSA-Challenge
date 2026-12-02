// Offline practice: javac Main.java Solution.java && java Main
// Input: n followed by n integers
// Example: 6 4 7 7 9 10 0
// One valid output: [4, 0]
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        Solution solver = new Solution();
        System.out.println(solver.findLonely(values));
    }
}
