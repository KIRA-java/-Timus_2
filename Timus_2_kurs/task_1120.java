package Timus_2_kurs;

import java.util.Scanner;

public class task_1120 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) return;

        long s = sc.nextLong();

        // Перебираем N от максимально возможного вниз
        // 2S = N * (2A + N - 1) => N^2 < 2S => N < sqrt(2S)
        for (long n = (long) Math.sqrt(2 * s) + 1; n >= 1; n--) {
            // Из формулы 2S = N * (2A + N - 1)
            // 2S/N = 2A + N - 1
            // 2A = 2S/N - N + 1

            if ((2 * s) % n == 0) {
                long val = (2 * s) / n - n + 1;
                if (val > 0 && val % 2 == 0) {
                    long a = val / 2;
                    System.out.println(a + " " + n);
                    return;
                }
            }
        }
    }
}