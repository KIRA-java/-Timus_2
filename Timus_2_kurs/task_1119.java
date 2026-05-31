import java.util.*;

public class task_1119 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        // Отмечаем диагонали в матрице
        boolean[][] diagonal = new boolean[n + 1][m + 1];
        for (int i = 0; i < k; i++) {
            diagonal[sc.nextInt()][sc.nextInt()] = true;
        }

        double[][] dp = new double[n + 1][m + 1];

        // Инициализация первой строки и столбца
        for (int i = 1; i <= n; i++) dp[i][0] = i * 100.0;
        for (int j = 1; j <= m; j++) dp[0][j] = j * 100.0;

        // Заполнение таблицы динамики
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                dp[i][j] = Math.min(dp[i - 1][j] + 100, dp[i][j - 1] + 100);
                if (diagonal[i][j]) {
                    dp[i][j] = Math.min(dp[i][j], dp[i - 1][j - 1] + 141.421356);
                }
            }
        }

        // Вывод результата, округленного до целого
        System.out.println(Math.round(dp[n][m]));
    }
}