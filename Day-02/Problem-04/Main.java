import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Solution solution = new Solution();
        System.out.println(solution.canConstruct(input.nextLine(), Integer.parseInt(input.nextLine())));
    }
}
