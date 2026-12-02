// Offline practice: javac Main.java Solution.java && java Main
// Input: limit, query count, then ball and color per query
// Example: 4 4 1 7 2 7 1 8 2 8
// One valid output: [1, 1, 2, 1]
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int limit = input.nextInt();
        int q = input.nextInt();
        int[][] queries = new int[q][2];
        for (int i = 0; i < q; i++) {
            queries[i][0] = input.nextInt();
            queries[i][1] = input.nextInt();
        }
        Solution solver = new Solution();
        System.out.println(Arrays.toString(solver.queryResults(limit, queries)));
    }
}
