package Timus_2_kurs;

import java.util.Scanner;

public class task_1110 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int y = scanner.nextInt();

        boolean found = false;

        // Перебираем все возможные значения X
        for (int x = 0; x < m; x++) {

            // Алгоритм быстрого возведения в степень по модулю: (x^n) % m
            int result = 1;
            int base = x % m;
            int exp = n;

            while (exp > 0) {
                // Если степень нечетная, умножаем текущий результат на базу
                if (exp % 2 == 1) {
                    result = (result * base) % m;
                }
                // Возводим базу в квадрат и уменьшаем степень вдвое
                base = (base * base) % m;
                exp /= 2;
            }

            // Если остаток совпал с Y, выводим X
            if (result == y) {
                if (found) {
                    System.out.print(" ");
                }
                System.out.print(x);
                found = true;
            }
        }

        // Если ни одного числа не нашлось
        if (!found) {
            System.out.print("-1");
        }
        System.out.println();
    }
}