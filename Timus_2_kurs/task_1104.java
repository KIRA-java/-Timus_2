package Timus_2_kurs;

import java.io.InputStream;

public class task_1104 {
    public static void main(String[] args) throws Exception {
        InputStream in = System.in;

        int sum = 0;
        int maxDigit = 0;

        int c = in.read();

        // Пропускаем возможные пробельные символы в начале
        while (c <= 32 && c != -1) {
            c = in.read();
        }

        // Читаем само число
        while (c > 32) {
            int val;
            if (c >= '0' && c <= '9') {
                val = c - '0';
            } else if (c >= 'A' && c <= 'Z') {
                val = c - 'A' + 10;
            } else {
                break; // Если попался мусорный символ
            }

            sum += val;
            if (val > maxDigit) {
                maxDigit = val;
            }

            c = in.read();
        }

        // Основание системы счисления должно быть как минимум 2
        // и строго больше максимальной цифры в записи числа.
        int startK = Math.max(2, maxDigit + 1);
        boolean found = false;

        for (int k = startK; k <= 36; k++) {
            if (sum % (k - 1) == 0) {
                System.out.println(k);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No solution.");
        }
    }
}