import java.util.Scanner;

public class task_1135 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        String s = sc.next();

        long totalTurns = 0;
        int countRight = 0; // количество '>' встреченных до текущего '<'

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '>') {
                countRight++;
            } else {
                // Встретили '<', значит он пройдет через всех текущих '>'
                totalTurns += countRight;
            }
        }

        System.out.println(totalTurns);
    }
}