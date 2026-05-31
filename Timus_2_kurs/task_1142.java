import java.util.Scanner;

public class task_1142 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Массив для хранения предвычисленных чисел Фубини
        int[] f = new int[11];
        f[0] = 1; // Базовый случай для пустой группы

        // Предвычисляем значения динамическим программированием
        for (int n = 1; n <= 10; n++) {
            int sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += c(n, i) * f[n - i];
            }
            f[n] = sum;
        }

        // Обработка входных данных до появления -1
        while (in.hasNextInt()) {
            int n = in.nextInt();
            if (n == -1) {
                break;
            }
            System.out.println(f[n]);
        }

        in.close();
    }

    // Метод для вычисления сочетаний C(n, k)
    private static int c(int n, int k) {
        if (k < 0 || k > n) return 0;
        if (k == 0 || k == n) return 1;

        // Для маленьких N можно считать напрямую через факториалы или циклом
        long res = 1;
        for (int i = 1; i <= k; i++) {
            res = res * (n - k + i) / i;
        }
        return (int) res;
    }
}