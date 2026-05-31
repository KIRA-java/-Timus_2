package Timus_2_kurs;

import java.util.Scanner;

public class task_1114 {
    // Метод для вычисления сочетаний C(n, k)
    public static long combinations(int n, int k) {
        if (k < 0 || k > n) return 0;
        if (k == 0 || k == n) return 1;
        if (k > n / 2) k = n - k;
        long res = 1;
        for (int i = 1; i <= k; i++) {
            res = res * (n - i + 1) / i;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Способов для красных шаров: C(A + N, N)
        // Способов для синих шаров: C(B + N, N)
        long waysA = combinations(a + n, n);
        long waysB = combinations(b + n, n);

        System.out.println(waysA * waysB);
    }
}