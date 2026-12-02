// Offline practice: javac Main.java Solution.java && java Main
// Input: n followed by n integers
// Example: 5 2 1 2 2 2
// One valid output: [[1], [0, 2], [3, 4]]
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        Solution solver = new Solution();
        System.out.println(solver.groupThePeople(values));
    }
}
